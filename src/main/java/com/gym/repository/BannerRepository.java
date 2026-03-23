package com.gym.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.entity.Banner;
@Repository
public interface BannerRepository extends JpaRepository<Banner, Long>{
	List<Banner> findByIsActiveTrueOrderByDisplayOrderAsc();
}
