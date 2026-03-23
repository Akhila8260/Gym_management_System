package com.gym.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gym.entity.Subscription;
import com.gym.repository.SubscriptionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminSubscriptionService {

    private final SubscriptionRepository repository;

    // ✅ CREATE
    public Subscription createSubscription(Subscription sub) {
        return repository.save(sub);
    }

    // ✅ GET ALL
    public List<Subscription> getAllSubscriptions() {
        return repository.findAll();
    }

    // ✅ GET ONLY ACTIVE (useful for users)
    public List<Subscription> getActiveSubscriptions() {
        return repository.findAll()
                .stream()
                .filter(Subscription::isActive)
                .toList();
    }

    // ✅ UPDATE
    public Subscription updateSubscription(Long id, Subscription updated) {
        Subscription sub = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        sub.setName(updated.getName());
        sub.setPrice(updated.getPrice());
        sub.setDuration(updated.getDuration());
        sub.setDescription(updated.getDescription());

        return repository.save(sub);
    }

    // ✅ ACTIVATE / DEACTIVATE
    public void toggleSubscriptionStatus(Long id) {
        Subscription sub = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        sub.setActive(!sub.isActive());
        repository.save(sub);
    }

    // ✅ DELETE (optional)
    public void deleteSubscription(Long id) {
        repository.deleteById(id);
    }
}