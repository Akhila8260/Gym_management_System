package com.gym.service;

import com.gym.repository.UserRepository;
import com.gym.repository.SubscriptionRepository;
import com.gym.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final UserRepository userRepository;
    private final SubscriptionRepository subscriptionRepository;
    private final TrainerRepository trainerRepository;

    public Map<String, Object> getStats() {

        Map<String, Object> data = new HashMap<>();

        data.put("totalUsers", userRepository.count());
        data.put("activeUsers", userRepository.countByIsActiveTrue());
        data.put("totalSubscriptions", subscriptionRepository.count());
        data.put("totalTrainers", trainerRepository.count());

        return data;
    }
}