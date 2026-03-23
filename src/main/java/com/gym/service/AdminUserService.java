package com.gym.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gym.entity.User;
import com.gym.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminUserService {

    private final UserRepository userRepository;

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // ACTIVATE / DEACTIVATE USER
    public void toggleUserStatus(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(!user.isActive());
        userRepository.save(user);
    }

    // DELETE USER
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }
}