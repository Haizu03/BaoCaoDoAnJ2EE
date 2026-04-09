package com.ume.petsalon.controller;

import com.ume.petsalon.entity.Contact;
import com.ume.petsalon.entity.Product;
import com.ume.petsalon.entity.ServiceEntity;
import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.repository.*;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final ProductRepository productRepository;
    private final ServiceRepository serviceRepository;
    private final PetRepository petRepository;
    private final SettingsRepository settingsRepository;
    private final ContactRepository contactRepository;
    private final SessionHelper sessionHelper;

    @GetMapping({ "/", "/home" })
    public String home(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        List<Product> featuredProducts = productRepository.findByIsFeaturedTrueAndIsActiveTrue();
        List<ServiceEntity> services = serviceRepository.findByIsFeaturedTrueAndIsActiveTrue();
        model.addAttribute("featuredProducts", featuredProducts.stream().limit(8).toList());
        model.addAttribute("services", services.stream().limit(6).toList());
        return "home";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(@RequestParam String fullName,
            @RequestParam String phone,
            @RequestParam String email,
            @RequestParam String subject,
            @RequestParam String message,
            RedirectAttributes ra) {
        Contact contact = Contact.builder()
                .fullName(fullName)
                .phone(phone)
                .email(email)
                .subject(subject)
                .message(message)
                .build();
        contactRepository.save(contact);
        ra.addFlashAttribute("contactSuccess",
                "Cảm ơn bạn! Tin nhắn đã được gửi thành công. Chúng tôi sẽ phản hồi sớm nhất có thể.");
        return "redirect:/contact";
    }
}
