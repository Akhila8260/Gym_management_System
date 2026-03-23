package com.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.entity.UserTrainer;
@Repository
public interface UserTrainerRepository extends JpaRepository<UserTrainer, Long> {

}
