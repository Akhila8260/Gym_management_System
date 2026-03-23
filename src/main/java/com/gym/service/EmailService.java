package com.gym.service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendResetEmail(String to, String token) {

        String resetLink = "http://localhost:3000/reset-password?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Reset Your Password");
        message.setText("Click link to reset password:\n" + resetLink);

        mailSender.send(message);
    }
    
    public void sendOtpEmail(String toEmail, String otp) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(toEmail);
            helper.setSubject("Gym Password Reset OTP");

            String htmlContent = """
                <div style="font-family:Arial; text-align:center;">
                    <h2 style="color:#2c3e50;">Gym Management System</h2>
                    <p>Your OTP for password reset is:</p>
                    <h1 style="color:#e74c3c;">%s</h1>
                    <p>This OTP is valid for 5 minutes.</p>
                </div>
            """.formatted(otp);

            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Email sending failed");
        }
    }
}