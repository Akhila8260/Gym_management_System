package com.gym.controller;

import com.gym.dto.auth.AuthResponse;
import com.gym.dto.auth.LoginRequest;
import com.gym.dto.auth.RegisterRequest;
import com.gym.entity.User;
import com.gym.service.AuthService;
import com.gym.service.GoogleAuthService;
import com.gym.service.JwtService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;
    private final GoogleAuthService googleAuthService;

    // ================= REGISTER =================
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req) {
        return authService.login(req);
    }

    // ================= REFRESH TOKEN =================
    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestParam String refreshToken) {
        return authService.refresh(refreshToken);
    }

    // ================= FORGOT PASSWORD =================
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody String email) {
        return authService.forgotPassword(email);
    }

    // ================= RESET PASSWORD =================
    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String token,
                                @RequestParam String newPassword) {
        return authService.resetPassword(token, newPassword);
    }

    // ================= GOOGLE LOGIN =================
    @PostMapping("/google")
    public AuthResponse googleLogin(@RequestParam String email,
                                    @RequestParam String name) {

        User user = googleAuthService.processGoogleLogin(email, name);

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                "",
                Collections.singleton(
                        new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
                )
        );

        String accessToken = jwtService.generateToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        return new AuthResponse(accessToken, refreshToken);
    }

    // ================= OTP =================
    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String email) {
        return authService.generateOtp(email);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email,
                            @RequestParam String otp) {
        return authService.verifyOtp(email, otp);
    }
}