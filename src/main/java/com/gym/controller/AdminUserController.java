package com.gym.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.gym.entity.User;
import com.gym.service.AdminUserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

    private final AdminUserService adminUserService;

    // GET ALL USERS
    @GetMapping
    public List<User> getAllUsers() {
        return adminUserService.getAllUsers();
    }

    // ACTIVATE / DEACTIVATE
    @PutMapping("/{id}/toggle")
    public String toggleUser(@PathVariable Long id) {
        adminUserService.toggleUserStatus(id);
        return "User status updated";
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        adminUserService.deleteUser(id);
        return "User deleted";
    }
}