package com.gym.service;

import com.gym.entity.Event;
import com.gym.entity.User;
import com.gym.repository.EventRepository;
import com.gym.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    // CREATE EVENT
    public Event create(Event event, Long adminId) {

        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Admin not found"));

        event.setCreatedBy(admin);

        return eventRepository.save(event);
    }

    // GET ALL
    public List<Event> getAll() {
        return eventRepository.findAll();
    }

    // GET ACTIVE
    public List<Event> getActive() {
        return eventRepository.findByIsActiveTrueOrderByEventDateAsc();
    }

    // UPDATE
    public Event update(Long id, Event updated) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setTitle(updated.getTitle());
        event.setDescription(updated.getDescription());
        event.setEventDate(updated.getEventDate());
        event.setLocation(updated.getLocation());

        return eventRepository.save(event);
    }

    // TOGGLE
    public String toggle(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        event.setActive(!event.isActive());
        eventRepository.save(event);

        return event.isActive() ? "Event Activated" : "Event Deactivated";
    }

    // DELETE
    public String delete(Long id) {
        eventRepository.deleteById(id);
        return "Event deleted";
    }
}