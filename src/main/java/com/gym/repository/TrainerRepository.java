package com.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.entity.Trainer;
@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Long> {
//	@Modifying
//	@Query("UPDATE User u SET u.trainer = null WHERE u.trainer.id = :trainerId")
//	void removeTrainerFromUsers(@Param("trainerId") Long trainerId);

}
