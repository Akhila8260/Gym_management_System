package com.gym.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gym.dto.admin.AdminRegisterRequest;
import com.gym.entity.Banner;
import com.gym.entity.Event;
import com.gym.entity.Gallery;
import com.gym.entity.Trainer;
import com.gym.service.AdminService;
import com.gym.service.BannerService;
import com.gym.service.DashboardService;
import com.gym.service.EventService;
import com.gym.service.GalleryService;
import com.gym.service.TrainerService;
import com.gym.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
	
	
	private final TrainerService trainerService;
	
	private final BannerService bannerService;
	
	private final EventService eventService;
	
	private final GalleryService galleryService;
	
	private final DashboardService dashboardService;
	private final AdminService adminService;

//    private final CloudinaryService cloudinaryService;
    private final UserService userService;
    

    // ===========================
    // 👤 USER MANAGEMENT
    // ===========================

    // Get all users
//    @GetMapping("/users")
//    public List<User> getAllUsers() {
//        return adminUserService.getAllUsers();
//    }

//    // Delete user
//    @DeleteMapping("/users/{id}")
//    public String deleteUser(@PathVariable Long id) {
//        adminUserService.deleteUser(id);
//        return "User deleted successfully";	
//    }

//    // ===========================
//    // 💳 SUBSCRIPTION MANAGEMENT
//    // ===========================
//
//    // Create subscription
//    @PostMapping("/subscriptions")
//    public Subscription createSubscription(@RequestBody Subscription subscription) {
//        return adminSubscriptionService.createSubscription(subscription);
//    }
//
//    // Get all subscriptions
//    @GetMapping("/subscriptions")
//    public List<Subscription> getAllSubscriptions() {
//        return adminSubscriptionService.getAllSubscriptions();
//    }
//
//    // Delete subscription
//    @DeleteMapping("/subscriptions/{id}")
//    public String deleteSubscription(@PathVariable Long id) {
//        adminSubscriptionService.deleteSubscription(id);
//        return "Subscription deleted successfully";
//    }

    // ===========================
    // 📸 IMAGE UPLOAD (Cloudinary)
    // ===========================

//    @PostMapping("/upload")
//    public String uploadImage(@RequestParam("file") MultipartFile file) {
//        return cloudinaryService.uploadFile(file);
//    }
    
    @PutMapping("/users/toggle/{id}")
    public ResponseEntity<?> toggleUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.toggleUserStatus(id));
    }
    
//    @PutMapping("/subscriptions/toggle/{id}")
//    public ResponseEntity<?> toggleSubscription(@PathVariable Long id) {
//        return ResponseEntity.ok(subscriptionService.toggle(id));
//    }
    
    @PostMapping("/trainers")
    public ResponseEntity<?> addTrainer(@RequestBody Trainer trainer) {
        return ResponseEntity.ok(trainerService.addTrainer(trainer));
    }
    
    @GetMapping("/trainers")
    public ResponseEntity<?> getAllTrainers() {
        return ResponseEntity.ok(trainerService.getAllTrainers());
    }
    
    @GetMapping("/trainers/{id}")
    public ResponseEntity<?> getTrainer(@PathVariable Long id) {
        return ResponseEntity.ok(trainerService.getTrainerById(id));
    }
    
    @PutMapping("/trainers/{id}")
    public ResponseEntity<?> updateTrainer(@PathVariable Long id,
                                           @RequestBody Trainer trainer) {
        return ResponseEntity.ok(trainerService.updateTrainer(id, trainer));
    }
    
    @PutMapping("/trainers/toggle/{id}")
    public ResponseEntity<?> toggleTrainer(@PathVariable Long id) {
        return ResponseEntity.ok(trainerService.toggleTrainer(id));
    }
    
    @PutMapping("/users/{userId}/assign-trainer/{trainerId}")
    public ResponseEntity<?> assignTrainer(
            @PathVariable Long userId,
            @PathVariable Long trainerId) {

        return ResponseEntity.ok(userService.assignTrainer(userId, trainerId));
    }
    @DeleteMapping("/trainers/{id}")
    public ResponseEntity<?> deleteTrainer(@PathVariable Long id) {
        return ResponseEntity.ok(trainerService.deleteTrainer(id));
    }
    
    
 // CREATE
    @PostMapping("/banners")
    public ResponseEntity<?> createBanner(@RequestBody Banner banner) {
        return ResponseEntity.ok(bannerService.create(banner));
    }

    // GET ALL
    @GetMapping("/banners")
    public ResponseEntity<?> getAllBanners() {
        return ResponseEntity.ok(bannerService.getAll());
    }

    // UPDATE
    @PutMapping("/banners/{id}")
    public ResponseEntity<?> updateBanner(@PathVariable Long id,
                                          @RequestBody Banner banner) {
        return ResponseEntity.ok(bannerService.update(id, banner));
    }

    // TOGGLE
    @PutMapping("/banners/toggle/{id}")
    public ResponseEntity<?> toggleBanner(@PathVariable Long id) {
        return ResponseEntity.ok(bannerService.toggle(id));
    }

    // DELETE
    @DeleteMapping("/banners/{id}")
    public ResponseEntity<?> deleteBanner(@PathVariable Long id) {
        return ResponseEntity.ok(bannerService.delete(id));
    }
    
    @PostMapping("/events/{adminId}")
    public ResponseEntity<?> createEvent(@RequestBody Event event,
                                         @PathVariable Long adminId) {
        return ResponseEntity.ok(eventService.create(event, adminId));
    }

    // GET ALL
    @GetMapping("/events")
    public ResponseEntity<?> getAllEvents() {
        return ResponseEntity.ok(eventService.getAll());
    }

    // UPDATE
    @PutMapping("/events/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable Long id,
                                         @RequestBody Event event) {
        return ResponseEntity.ok(eventService.update(id, event));
    }

    // TOGGLE
    @PutMapping("/events/toggle/{id}")
    public ResponseEntity<?> toggleEvent(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.toggle(id));
    }

    // DELETE
    @DeleteMapping("/events/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.delete(id));
    }
    
 // UPLOAD IMAGE
    @PostMapping("/gallery/{adminId}")
    public ResponseEntity<?> uploadImage(@RequestBody Gallery gallery,
                                         @PathVariable Long adminId) {
        return ResponseEntity.ok(galleryService.upload(gallery, adminId));
    }

    // GET ALL
    @GetMapping("/gallery")
    public ResponseEntity<?> getGallery() {
        return ResponseEntity.ok(galleryService.getAll());
    }

    // DELETE
    @DeleteMapping("/gallery/{id}")
    public ResponseEntity<?> deleteGallery(@PathVariable Long id) {
        return ResponseEntity.ok(galleryService.delete(id));
    }
    
    
    @GetMapping("/dashboard")
    public ResponseEntity<?> dashboard() {
        return ResponseEntity.ok(dashboardService.getStats());
    }
    
    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createAdmin(@RequestBody AdminRegisterRequest request) {
        return ResponseEntity.ok(adminService.createAdmin(request));
    }
    
}