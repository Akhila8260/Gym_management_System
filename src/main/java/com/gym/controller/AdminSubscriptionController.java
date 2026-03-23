package com.gym.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.gym.entity.Subscription;
import com.gym.service.AdminSubscriptionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin/subscriptions")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminSubscriptionController {

    private final AdminSubscriptionService service;

    // ✅ CREATE
    @PostMapping
    public Subscription create(@RequestBody Subscription sub) {
        return service.createSubscription(sub);
    }

    // ✅ GET ALL
    @GetMapping
    public List<Subscription> getAll() {
        return service.getAllSubscriptions();
    }

    // ✅ GET ACTIVE (optional but useful)
    @GetMapping("/active")
    public List<Subscription> getActive() {
        return service.getActiveSubscriptions();
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public Subscription update(@PathVariable Long id,
                               @RequestBody Subscription sub) {
        return service.updateSubscription(id, sub);
    }

    // ✅ ACTIVATE / DEACTIVATE
    @PutMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id) {
        service.toggleSubscriptionStatus(id);
        return "Subscription status updated";
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteSubscription(id);
        return "Subscription deleted";
    }
}