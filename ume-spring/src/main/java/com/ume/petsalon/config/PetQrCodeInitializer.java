package com.ume.petsalon.config;

import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PetQrCodeInitializer implements CommandLineRunner {
    private final PetRepository petRepository;

    @Override
    public void run(String... args) {
        petRepository.findAll().stream()
                .filter(pet -> pet.getQrCode() == null)
                .forEach(pet -> {
                    pet.setQrCode("PET-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
                    petRepository.save(pet);
                });
    }
}
