package com.gym.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gym.entity.User;
@Repository
public interface UserRepository extends JpaRepository<User,Long> {
	Optional<User> findByEmail(String email);
	Optional<User> findById(Long id);
	 Page<User> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
	            String name, String email, Pageable pageable
	    );

	    long countByIsActiveTrue();
	    @Modifying
	    @Query("UPDATE User u SET u.trainer = null WHERE u.trainer.id = :trainerId")
	    void removeTrainerFromUsers(@Param("trainerId") Long trainerId);

}
