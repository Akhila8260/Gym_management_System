package com.gym.service;

import com.gym.dto.admin.AdminRegisterRequest;
import com.gym.entity.User;
import com.gym.enums.Provider;
import com.gym.enums.RoleName;
import com.gym.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public String createAdmin(AdminRegisterRequest req) {

        // ✅ Check email exists
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        // ✅ Create admin
        User admin = new User();
        admin.setName(req.getName());
        admin.setEmail(req.getEmail());
        admin.setPassword(passwordEncoder.encode(req.getPassword()));
        admin.setPhone(req.getPhone());
        admin.setRole(RoleName.ADMIN);
        admin.setProvider(Provider.LOCAL);
        admin.setActive(true);

        userRepository.save(admin);

        return "Admin created successfully";
    }
}