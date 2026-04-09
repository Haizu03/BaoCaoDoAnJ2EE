package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.repository.PetRepository;
import com.ume.petsalon.repository.UserRepository;
import com.ume.petsalon.service.FileStorageService;
import com.ume.petsalon.service.SessionHelper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/admin/pets")
public class AdminPetController {

    private final PetRepository petRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;
    private final SessionHelper sessionHelper;

    public AdminPetController(PetRepository petRepository, UserRepository userRepository,
            FileStorageService fileStorageService, SessionHelper sessionHelper) {
        this.petRepository = petRepository;
        this.userRepository = userRepository;
        this.fileStorageService = fileStorageService;
        this.sessionHelper = sessionHelper;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
            @RequestParam(required = false) String status,
            Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Page<Pet> pets;
        if ("PENDING".equals(status)) {
            pets = petRepository.findByListingStatusOrderByCreatedAtDesc(
                    Pet.ListingStatus.PENDING, PageRequest.of(page, 20));
        } else {
            pets = petRepository.findAll(PageRequest.of(page, 20, Sort.by("createdAt").descending()));
        }
        model.addAttribute("pets", pets);
        model.addAttribute("filterStatus", status);
        long pendingCount = petRepository.countByListingStatus(Pet.ListingStatus.PENDING);
        model.addAttribute("pendingPetCount", pendingCount);
        return "admin/pets";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("pet", new Pet());
        model.addAttribute("users", userRepository.findAll());
        return "admin/pet-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String name,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String breed,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String ageUnit,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Double weight,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String healthNotes,
            @RequestParam(required = false) String listingType,
            @RequestParam(required = false) BigDecimal listingPrice,
            @RequestParam(required = false) BigDecimal originalPrice,
            @RequestParam(required = false, defaultValue = "false") boolean vaccinated,
            @RequestParam(required = false, defaultValue = "false") boolean neutered,
            @RequestParam(required = false, defaultValue = "false") boolean featured,
            @RequestParam(required = false, defaultValue = "true") boolean active,
            @RequestParam(required = false) Long ownerId,
            @RequestParam(required = false) MultipartFile imageFile,
            RedirectAttributes ra) {
        Pet pet = new Pet();
        pet.setName(name);
        pet.setType(type);
        pet.setBreed(breed);
        pet.setAge(age);
        pet.setAgeUnit(ageUnit);
        pet.setGender(gender);
        pet.setWeight(weight);
        pet.setColor(color);
        pet.setOrigin(origin);
        pet.setDescription(description);
        pet.setHealthNotes(healthNotes);
        pet.setListingType(listingType != null ? Pet.ListingType.valueOf(listingType) : Pet.ListingType.NONE);
        pet.setListingPrice(listingPrice);
        pet.setOriginalPrice(originalPrice);
        if (pet.getListingType() != Pet.ListingType.NONE) {
            pet.setListingStatus(Pet.ListingStatus.APPROVED);
        }
        pet.setVaccinated(vaccinated);
        pet.setNeutered(neutered);
        pet.setFeatured(featured);
        pet.setActive(active);
        if (ownerId != null) {
            pet.setOwner(userRepository.findById(ownerId).orElse(null));
        }
        if (imageFile != null && !imageFile.isEmpty()) {
            pet.setImageUrl(fileStorageService.store(imageFile, "pets"));
        }
        petRepository.save(pet);
        ra.addFlashAttribute("success", "Thêm thú cưng thành công!");
        return "redirect:/admin/pets";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("pet", petRepository.findWithOwnerById(id).orElseThrow());
        return "admin/pet-detail";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("pet", petRepository.findById(id).orElseThrow());
        model.addAttribute("users", userRepository.findAll());
        return "admin/pet-form";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id,
            @RequestParam String name,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String breed,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String ageUnit,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Double weight,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String origin,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) String healthNotes,
            @RequestParam(required = false) String listingType,
            @RequestParam(required = false) BigDecimal listingPrice,
            @RequestParam(required = false) BigDecimal originalPrice,
            @RequestParam(required = false, defaultValue = "false") boolean vaccinated,
            @RequestParam(required = false, defaultValue = "false") boolean neutered,
            @RequestParam(required = false, defaultValue = "false") boolean featured,
            @RequestParam(required = false, defaultValue = "false") boolean active,
            @RequestParam(required = false) Long ownerId,
            @RequestParam(required = false) MultipartFile imageFile,
            RedirectAttributes ra) {
        Pet pet = petRepository.findById(id).orElseThrow();
        pet.setName(name);
        pet.setType(type);
        pet.setBreed(breed);
        pet.setAge(age);
        pet.setAgeUnit(ageUnit);
        pet.setGender(gender);
        pet.setWeight(weight);
        pet.setColor(color);
        pet.setOrigin(origin);
        pet.setDescription(description);
        pet.setHealthNotes(healthNotes);
        pet.setListingType(listingType != null ? Pet.ListingType.valueOf(listingType) : Pet.ListingType.NONE);
        pet.setListingPrice(listingPrice);
        pet.setOriginalPrice(originalPrice);
        if (pet.getListingType() != Pet.ListingType.NONE) {
            pet.setListingStatus(Pet.ListingStatus.APPROVED);
        }
        pet.setVaccinated(vaccinated);
        pet.setNeutered(neutered);
        pet.setFeatured(featured);
        pet.setActive(active);
        if (ownerId != null) {
            pet.setOwner(userRepository.findById(ownerId).orElse(null));
        } else {
            pet.setOwner(null);
        }
        if (imageFile != null && !imageFile.isEmpty()) {
            pet.setImageUrl(fileStorageService.store(imageFile, "pets"));
        }
        petRepository.save(pet);
        ra.addFlashAttribute("success", "Cập nhật thú cưng thành công!");
        return "redirect:/admin/pets";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        petRepository.deleteById(id);
        ra.addFlashAttribute("success", "Đã xóa thú cưng!");
        return "redirect:/admin/pets";
    }

    @PostMapping("/{id}/approve")
    public String approve(@PathVariable Long id, RedirectAttributes ra) {
        Pet pet = petRepository.findById(id).orElseThrow();
        pet.setListingStatus(Pet.ListingStatus.APPROVED);
        pet.setActive(true);
        pet.setAdminFeedback(null);
        petRepository.save(pet);
        ra.addFlashAttribute("success", "Đã duyệt thú cưng \"" + pet.getName() + "\" thành công!");
        return "redirect:/admin/pets/" + id;
    }

    @PostMapping("/{id}/reject")
    public String reject(@PathVariable Long id,
            @RequestParam(required = false) String adminFeedback,
            RedirectAttributes ra) {
        Pet pet = petRepository.findById(id).orElseThrow();
        pet.setListingStatus(Pet.ListingStatus.REJECTED);
        pet.setAdminFeedback(adminFeedback);
        petRepository.save(pet);
        ra.addFlashAttribute("success", "Đã từ chối thú cưng \"" + pet.getName() + "\".");
        return "redirect:/admin/pets/" + id;
    }
}
