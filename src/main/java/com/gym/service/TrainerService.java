package com.gym.service;

import com.gym.entity.Trainer;
import com.gym.repository.TrainerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainerService {

    private final TrainerRepository trainerRepository;

    // ✅ CREATE
    public Trainer addTrainer(Trainer trainer) {
        return trainerRepository.save(trainer);
    }

    // ✅ READ ALL
    public List<Trainer> getAllTrainers() {
        return trainerRepository.findAll();
    }

    // ✅ READ BY ID
    public Trainer getTrainerById(Long id) {
        return trainerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trainer not found with id: " + id));
    }

    // ✅ UPDATE
    public Trainer updateTrainer(Long id, Trainer updatedTrainer) {
        Trainer trainer = getTrainerById(id);

        trainer.setName(updatedTrainer.getName());
        trainer.setEmail(updatedTrainer.getEmail());
        trainer.setPhone(updatedTrainer.getPhone());
        trainer.setSpecialization(updatedTrainer.getSpecialization());
        trainer.setExperience(updatedTrainer.getExperience());
        trainer.setPricePerMonth(updatedTrainer.getPricePerMonth());
        trainer.setAvailable(updatedTrainer.isAvailable());
        trainer.setImageUrl(updatedTrainer.getImageUrl());

        return trainerRepository.save(trainer);
    }

    // ✅ TOGGLE (Soft Delete / Activate-Deactivate)
    public String toggleTrainer(Long id) {
        Trainer trainer = getTrainerById(id);

        trainer.setAvailable(!trainer.isAvailable());

        trainerRepository.save(trainer);

        return trainer.isAvailable() ? "Trainer Activated" : "Trainer Deactivated";
    }
}