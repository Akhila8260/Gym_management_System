package com.gym.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gym.service.BannerService;
import com.gym.service.EventService;
import com.gym.service.GalleryService;
@RestController
@RequestMapping("/api/user")
public class UserController {
	
	@Autowired
	private BannerService bannerService;
	@Autowired
	private EventService eventService;
	@Autowired
	private GalleryService galleryService;
	
	@GetMapping("/banners")
	public ResponseEntity<?> getActiveBanners() {
	    return ResponseEntity.ok(bannerService.getActive());
	}
	
	@GetMapping("/events")
	public ResponseEntity<?> getEvents() {
	    return ResponseEntity.ok(eventService.getActive());
	}
	
	@GetMapping("/gallery")
	public ResponseEntity<?> getGalleryForUser() {
	    return ResponseEntity.ok(galleryService.getAll());
	}

}
