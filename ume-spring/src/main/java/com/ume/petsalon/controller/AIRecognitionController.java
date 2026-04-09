package com.ume.petsalon.controller;

import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.repository.PetRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class AIRecognitionController {

    private final PetRepository petRepository;

    public AIRecognitionController(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    @GetMapping("/ai-recognition")
    public String recognitionPage() {
        return "ai-recognition";
    }

    @PostMapping("/api/ai-recognition/related-pets")
    @ResponseBody
    public ResponseEntity<?> getRelatedPets(@RequestBody Map<String, List<String>> request) {
        List<String> detectedAnimals = request.get("animals");
        if (detectedAnimals == null || detectedAnimals.isEmpty()) {
            return ResponseEntity.ok(Map.of("pets", List.of()));
        }

        // Map COCO-SSD labels to database pet types
        Map<String, List<String>> labelToTypes = Map.of(
                "dog", List.of("Dog", "Chó"),
                "cat", List.of("Cat", "Mèo"),
                "bird", List.of("Bird", "Chim"),
                "horse", List.of("Horse", "Ngựa"));

        Set<String> typesToSearch = new LinkedHashSet<>();
        for (String animal : detectedAnimals) {
            String lower = animal.toLowerCase().trim();
            List<String> types = labelToTypes.get(lower);
            if (types != null) {
                typesToSearch.addAll(types);
            }
        }

        List<Pet> relatedPets = new ArrayList<>();
        for (String type : typesToSearch) {
            List<Pet> found = petRepository.findByTypeIgnoreCaseAndIsActiveTrueAndListingTypeNotAndListingStatus(
                    type, Pet.ListingType.NONE, Pet.ListingStatus.APPROVED);
            relatedPets.addAll(found);
        }

        // Remove duplicates and limit to 8
        List<Map<String, Object>> petMaps = relatedPets.stream()
                .collect(Collectors.toMap(Pet::getId, p -> p, (a, b) -> a, LinkedHashMap::new))
                .values().stream()
                .limit(8)
                .map(this::petToMap)
                .collect(Collectors.toList());

        return ResponseEntity.ok(Map.of("pets", petMaps));
    }

    private Map<String, Object> petToMap(Pet pet) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", pet.getId());
        map.put("name", pet.getName());
        map.put("type", pet.getType());
        map.put("breed", pet.getBreed());
        map.put("age", pet.getAge());
        map.put("ageUnit", pet.getAgeUnit());
        map.put("gender", pet.getGender());
        map.put("imageUrl", pet.getImageUrl());
        map.put("listingType", pet.getListingType() != null ? pet.getListingType().name() : null);
        map.put("listingPrice", pet.getListingPrice());
        return map;
    }
}
