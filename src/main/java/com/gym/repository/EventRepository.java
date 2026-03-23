package com.gym.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gym.entity.Event;
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
	
	List<Event> findByIsActiveTrueOrderByEventDateAsc();

}
