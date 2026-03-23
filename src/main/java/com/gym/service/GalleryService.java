package com.gym.service;

import com.gym.entity.Gallery;
import com.gym.entity.User;
import com.gym.repository.GalleryRepository;
import com.gym.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GalleryService {

    private final GalleryRepository galleryRepository;
    private final UserRepository userRepository;

    public Gallery upload(Gallery gallery, Long adminId) {

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        gallery.setUploadedBy(admin);

        return galleryRepository.save(gallery);
    }

    public List<Gallery> getAll() {
        return galleryRepository.findAllByOrderByCreatedAtDesc();
    }

    public String delete(Long id) {
        galleryRepository.deleteById(id);
        return "Deleted";
    }
}