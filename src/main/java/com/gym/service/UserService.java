package com.gym.service;

import com.gym.entity.Subscription;
import com.gym.entity.Trainer;
import com.gym.entity.User;
import com.gym.repository.SubscriptionRepository;
import com.gym.repository.TrainerRepository;
import com.gym.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final TrainerRepository trainerRepository;

    // 🔄 ACTIVATE / DEACTIVATE USER
    public String toggleUserStatus(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        user.setActive(!user.isActive());

        userRepository.save(user);

        return user.isActive() ? "User Activated" : "User Deactivated";
    }

    // 💳 ASSIGN SUBSCRIPTION
    public String assignSubscription(Long userId, Long subscriptionId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isActive()) {
            throw new RuntimeException("User is inactive");
        }

        Subscription sub = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        if (!sub.isActive()) {
            throw new RuntimeException("Subscription is not active");
        }

        user.setSubscription(sub);

        LocalDateTime now = LocalDateTime.now();

        user.setSubscriptionStart(now);
        user.setSubscriptionEnd(now.plusDays(sub.getDuration()));

        userRepository.save(user);

        return "Subscription assigned successfully";
    }

    // 🏋️ ASSIGN TRAINER
    public String assignTrainer(Long userId, Long trainerId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isActive()) {
            throw new RuntimeException("User is inactive");
        }

        Trainer trainer = trainerRepository.findById(trainerId)
                .orElseThrow(() -> new RuntimeException("Trainer not found"));

        // ✅ FIXED HERE
        if (!trainer.isAvailable()) {
            throw new RuntimeException("Trainer is not available");
        }

        user.setTrainer(trainer);

        userRepository.save(user);

        return "Trainer assigned successfully";
    }
}