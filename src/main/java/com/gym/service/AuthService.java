package com.gym.service;

import com.gym.dto.auth.AuthResponse;
import com.gym.dto.auth.LoginRequest;
import com.gym.dto.auth.RegisterRequest;
import com.gym.entity.Otp;
import com.gym.entity.PasswordResetToken;
import com.gym.entity.Subscription;
import com.gym.entity.User;
import com.gym.entity.UserSubscription;
import com.gym.enums.Provider;
import com.gym.enums.RoleName;
import com.gym.repository.OtpRepository;
import com.gym.repository.PasswordResetTokenRepository;
import com.gym.repository.SubscriptionRepository;
import com.gym.repository.UserRepository;
import com.gym.repository.UserSubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtService jwtService;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final PasswordResetTokenRepository tokenRepo;
    private final EmailService emailService;
    private final OtpRepository otpRepository;
    private final AuthenticationManager authenticationManager;
    private final SubscriptionRepository subscriptionRepo;
    private final UserSubscriptionRepository userSubscriptionRepo;

    // ================= REGISTER =================
    public String register(RegisterRequest req) {

        if (userRepo.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        if (req.getSubscriptionId() == null) {
            throw new RuntimeException("Subscription ID is required");
        }

        Subscription subscription = subscriptionRepo.findById(req.getSubscriptionId())
                .orElseThrow(() -> new RuntimeException("Subscription plan not found"));

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(RoleName.USER);
        user.setProvider(Provider.LOCAL);
        user.setActive(true);

        // Set subscription directly on User entity
        user.setSubscription(subscription);

        // Convert LocalDate → LocalDateTime for User entity
        if (req.getSubscriptionStart() != null)
            user.setSubscriptionStart(req.getSubscriptionStart().atStartOfDay());
        if (req.getSubscriptionEnd() != null)
            user.setSubscriptionEnd(req.getSubscriptionEnd().atStartOfDay());

        // Auto-assign trainer from subscription plan
        if (subscription.getTrainer() != null)
            user.setTrainer(subscription.getTrainer());

        userRepo.save(user);

        // Also save UserSubscription record
        UserSubscription userSub = new UserSubscription();
        userSub.setUser(user);
        userSub.setSubscription(subscription);
        userSub.setStartDate(req.getSubscriptionStart());
        userSub.setEndDate(req.getSubscriptionEnd());
        userSub.setStatus("ACTIVE");
        userSubscriptionRepo.save(userSub);

        return "User Registered Successfully";
    }
    // ================= LOGIN =================
    public AuthResponse login(LoginRequest req) {

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
        );

        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );

        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        return new AuthResponse(accessToken, refreshToken);
    }

    // ================= REFRESH TOKEN =================
    public AuthResponse refresh(String refreshToken) {

        String username = jwtService.extractUsername(refreshToken);

        User user = userRepo.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );

        if (!jwtService.isTokenValid(refreshToken, userDetails)) {
            throw new RuntimeException("Invalid refresh token");
        }

        return new AuthResponse(jwtService.generateToken(userDetails), refreshToken);
    }

    // ================= FORGOT PASSWORD =================
    public String forgotPassword(String email) {

        userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = new PasswordResetToken();
        resetToken.setEmail(email);
        resetToken.setToken(token);
        resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
        resetToken.setUsed(false);
        tokenRepo.save(resetToken);

        emailService.sendResetEmail(email, token);

        return "Reset link sent to email";
    }

    // ================= RESET PASSWORD =================
    public String resetPassword(String token, String newPassword) {

        PasswordResetToken resetToken = tokenRepo.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        if (resetToken.isUsed()) throw new RuntimeException("Token already used");
        if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) throw new RuntimeException("Token expired");

        User user = userRepo.findByEmail(resetToken.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepo.save(user);

        resetToken.setUsed(true);
        tokenRepo.save(resetToken);

        return "Password reset successful";
    }

    // ================= OTP =================
    public String generateOtp(String email) {

        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);

        Otp otpEntity = new Otp();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));
        otpRepository.save(otpEntity);

        emailService.sendOtpEmail(email, otp);

        return "OTP sent to email";
    }

    public String verifyOtp(String email, String otp) {

        Otp otpEntity = otpRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (otpEntity.getExpiryTime().isBefore(LocalDateTime.now())) throw new RuntimeException("OTP expired");
        if (!otpEntity.getOtp().equals(otp)) throw new RuntimeException("Invalid OTP");

        return "OTP verified";
    }
}