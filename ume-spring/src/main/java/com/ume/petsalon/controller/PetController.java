package com.ume.petsalon.controller;

import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.entity.User;
import com.ume.petsalon.repository.PetRepository;
import com.ume.petsalon.service.FileStorageService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class PetController {
    private final PetRepository petRepository;
    private final FileStorageService fileStorageService;
    private final SessionHelper sessionHelper;

    @GetMapping("/pets")
    public String pets(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String keyword,
            Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());

        String normalizedType = type != null && !type.isBlank() ? type.trim() : null;
        String normalizedKeyword = keyword != null && !keyword.isBlank() ? keyword.trim() : null;

        List<Pet> pets;
        if (normalizedType != null) {
            pets = petRepository.findByTypeIgnoreCaseAndIsActiveTrueAndListingTypeNotAndListingStatus(
                    normalizedType, Pet.ListingType.NONE, Pet.ListingStatus.APPROVED);
        } else {
            Page<Pet> petPage = petRepository.findByListingTypeNotAndIsActiveTrueAndListingStatus(
                    Pet.ListingType.NONE, Pet.ListingStatus.APPROVED,
                    PageRequest.of(page, size, Sort.by("createdAt").descending()));
            pets = petPage.getContent();
        }

        if (normalizedKeyword != null) {
            String q = normalizedKeyword.toLowerCase(Locale.ROOT);
            pets = pets.stream()
                    .filter(pet -> containsIgnoreCase(pet.getName(), q)
                            || containsIgnoreCase(pet.getType(), q)
                            || containsIgnoreCase(pet.getBreed(), q)
                            || containsIgnoreCase(pet.getDescription(), q))
                    .collect(Collectors.toList());
        }

        Page<Pet> pageResult = new PageImpl<>(pets, PageRequest.of(page, size, Sort.by("createdAt").descending()), pets.size());
        model.addAttribute("pets", pets);
        model.addAttribute("page", pageResult);
        model.addAttribute("selectedType", normalizedType);
        model.addAttribute("keyword", normalizedKeyword);
        return "pets";
    }

    private boolean containsIgnoreCase(String value, String keywordLower) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(keywordLower);
    }

    @GetMapping("/pets/{id}")
    public String petDetail(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Pet pet = petRepository.findWithOwnerById(id)
                .orElseThrow(() -> new RuntimeException("Thú cưng không tồn tại"));
        model.addAttribute("pet", pet);
        return "pet-detail";
    }

    @GetMapping("/my-pets")
    public String myPets(Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);
        List<Pet> pets = petRepository.findByOwnerId(user.getId());
        model.addAttribute("pets", pets);
        return "my-pets";
    }

    @GetMapping("/my-pets/{id}")
    public String myPetDetail(@PathVariable Long id, Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Thú cưng không tồn tại"));
        if (!pet.getOwner().getId().equals(user.getId())) {
            return "redirect:/my-pets";
        }
        model.addAttribute("pet", pet);
        return "my-pet-detail";
    }

    @PostMapping("/my-pets/{id}/edit")
    public String editMyPet(@PathVariable Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String breed,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String ageUnit,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Double weight,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String listingType,
            @RequestParam(required = false) java.math.BigDecimal listingPrice,
            @RequestParam(required = false) String listingDescription,
            @RequestParam(required = false) MultipartFile image,
            RedirectAttributes ra) {
        User user = sessionHelper.getCurrentUser();
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Thú cưng không tồn tại"));
        if (!pet.getOwner().getId().equals(user.getId())) {
            return "redirect:/my-pets";
        }

        pet.setName(name);
        pet.setType(type);
        pet.setBreed(breed);
        pet.setAge(age);
        pet.setAgeUnit(ageUnit);
        pet.setGender(gender);
        pet.setWeight(weight);
        pet.setColor(color);
        pet.setDescription(description);
        pet.setListingDescription(listingDescription);

        if (image != null && !image.isEmpty()) {
            pet.setImageUrl(fileStorageService.store(image, "pets"));
        }

        Pet.ListingType newType = (listingType != null && !"NONE".equals(listingType))
                ? Pet.ListingType.valueOf(listingType)
                : Pet.ListingType.NONE;
        Pet.ListingType oldType = pet.getListingType();

        if (newType == Pet.ListingType.NONE) {
            pet.setListingType(Pet.ListingType.NONE);
            pet.setListingStatus(Pet.ListingStatus.NONE);
            pet.setListingPrice(null);
        } else {
            pet.setListingType(newType);
            pet.setListingPrice(listingPrice);
            if (oldType != newType || pet.getListingStatus() == Pet.ListingStatus.NONE
                    || pet.getListingStatus() == Pet.ListingStatus.REJECTED) {
                pet.setListingStatus(Pet.ListingStatus.PENDING);
                pet.setAdminFeedback(null);
            }
        }

        petRepository.save(pet);
        ra.addFlashAttribute("success", "Cập nhật thú cưng thành công!");
        return "redirect:/my-pets/" + id;
    }

    @GetMapping("/my-pets/add")
    public String addPetForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("pet", new Pet());
        return "pet-form";
    }

    @PostMapping("/my-pets/add")
    public String addPet(@ModelAttribute Pet pet,
            @RequestParam(required = false) MultipartFile image,
            @RequestParam(required = false) String listingType,
            @RequestParam(required = false) java.math.BigDecimal listingPrice,
            @RequestParam(required = false) String listingDescription,
            RedirectAttributes redirectAttrs) {
        User user = sessionHelper.getCurrentUser();
        pet.setOwner(user);
        if (image != null && !image.isEmpty()) {
            pet.setImageUrl(fileStorageService.store(image, "pets"));
        }

        if (listingType != null && !"NONE".equals(listingType)) {
            pet.setListingType(Pet.ListingType.valueOf(listingType));
            pet.setListingStatus(Pet.ListingStatus.PENDING);
            pet.setListingPrice(listingPrice);
            pet.setListingDescription(listingDescription);
        } else {
            pet.setListingType(Pet.ListingType.NONE);
            pet.setListingStatus(Pet.ListingStatus.NONE);
        }

        petRepository.save(pet);
        String msg = pet.getListingStatus() == Pet.ListingStatus.PENDING
                ? "Thêm thú cưng thành công! Yêu cầu đăng bán/nhận nuôi đang chờ admin duyệt."
                : "Thêm thú cưng thành công!";
        redirectAttrs.addFlashAttribute("success", msg);
        return "redirect:/my-pets";
    }
}
