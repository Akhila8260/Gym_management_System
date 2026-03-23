package com.gym.service;

import com.gym.entity.Subscription;
import com.gym.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    // ✅ CREATE WITH VALIDATION
    public Subscription create(Subscription sub) {

        subscriptionRepository.findByNameIgnoreCase(sub.getName())
                .ifPresent(s -> {
                    throw new RuntimeException("Subscription already exists");
                });

        return subscriptionRepository.save(sub);
    }

    // ✅ GET ALL
    public List<Subscription> getAll() {
        return subscriptionRepository.findAll();
    }

    // ✅ UPDATE
    public Subscription update(Long id, Subscription updated) {

        Subscription sub = subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        sub.setName(updated.getName());
        sub.setPrice(updated.getPrice());
        sub.setDuration(updated.getDuration());

        return subscriptionRepository.save(sub);
    }

    // ✅ TOGGLE
    public String toggle(Long id) {
        Subscription sub = subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        sub.setActive(!sub.isActive());
        subscriptionRepository.save(sub);

        return sub.isActive() ? "Activated" : "Deactivated";
    }
}