package com.gym.controller;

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

    // ==========================
    // 🔐 REGISTER
    // ==========================
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    // ==========================
    // 🔐 LOGIN (JWT)
    // ==========================
    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {
        return authService.login(req); // should return JWT
    }

    // ==========================
    // 🔑 FORGOT PASSWORD
    // ==========================
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String email) {
        return authService.forgotPassword(email);
    }

    // ==========================
    // 🔁 RESET PASSWORD
    // ==========================
    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String token,
                                @RequestParam String newPassword) {
        return authService.resetPassword(token, newPassword);
    }

    // ==========================
    // 🔵 GOOGLE LOGIN (IMPORTANT)
    // ==========================
    @PostMapping("/google")
    public String googleLogin(@RequestParam String email,
                              @RequestParam String name) {

        // ✅ Create or fetch user
        User user = googleAuthService.processGoogleLogin(email, name);

        // ✅ Convert to UserDetails (VERY IMPORTANT for roles)
        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                "",
                Collections.singleton(
                        new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
                )
        );

        // ✅ Generate JWT
        return jwtService.generateToken(userDetails);
    }
    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String email) {
        return authService.generateOtp(email);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email, @RequestParam String otp) {
        return authService.verifyOtp(email, otp);
    }
}