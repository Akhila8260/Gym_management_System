package com.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.entity.UserSubscription;
@Repository
public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long>{

}
