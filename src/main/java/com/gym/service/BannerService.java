package com.gym.service;

import com.gym.entity.Banner;
import com.gym.repository.BannerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerService {

    private final BannerRepository bannerRepository;

    // CREATE
    public Banner create(Banner banner) {
        return bannerRepository.save(banner);
    }

    // GET ALL (ADMIN)
    public List<Banner> getAll() {
        return bannerRepository.findAll();
    }

    // GET ACTIVE (USER)
    public List<Banner> getActive() {
        return bannerRepository.findByIsActiveTrueOrderByDisplayOrderAsc();
    }

    // UPDATE
    public Banner update(Long id, Banner updated) {
        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Banner not found"));

        banner.setTitle(updated.getTitle());
        banner.setSubtitle(updated.getSubtitle());
        banner.setImageUrl(updated.getImageUrl());
        banner.setRedirectUrl(updated.getRedirectUrl());
        banner.setDisplayOrder(updated.getDisplayOrder());

        return bannerRepository.save(banner);
    }

    // TOGGLE
    public String toggle(Long id) {
        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Banner not found"));

        banner.setActive(!banner.isActive());
        bannerRepository.save(banner);

        return banner.isActive() ? "Banner Activated" : "Banner Deactivated";
    }

    // DELETE
    public String delete(Long id) {
        bannerRepository.deleteById(id);
        return "Banner deleted";
    }
}