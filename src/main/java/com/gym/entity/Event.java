package com.gym.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private LocalDateTime eventDate;

    private String location;

    private boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy; // Admin

    private LocalDateTime createdAt = LocalDateTime.now();
}