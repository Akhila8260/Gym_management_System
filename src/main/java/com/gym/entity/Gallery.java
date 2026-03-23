package com.gym.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "gallery")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Gallery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String imageUrl;

    private String title;

    private String description;

    @ManyToOne
    @JoinColumn(name = "uploaded_by")
    private User uploadedBy; // Admin

    private LocalDateTime createdAt = LocalDateTime.now();
}