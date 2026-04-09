package com.ume.petsalon.controller;

import com.ume.petsalon.entity.User;
import com.ume.petsalon.service.UserService;
import com.ume.petsalon.service.SessionHelper;
import com.ume.petsalon.service.FileStorageService;
import com.ume.petsalon.repository.OrderRepository;
import com.ume.petsalon.repository.AppointmentRepository;
import com.ume.petsalon.repository.PetRepository;
import com.ume.petsalon.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final SessionHelper sessionHelper;
    private final FileStorageService fileStorageService;
    private final OrderRepository orderRepository;
    private final AppointmentRepository appointmentRepository;
    private final PetRepository petRepository;
    private final ContactRepository contactRepository;

    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Email hoặc mật khẩu không đúng");
        }
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String email,
            @RequestParam String password,
            @RequestParam String fullName,
            @RequestParam(required = false) String phoneNumber,
            RedirectAttributes redirectAttributes) {
        try {
            userService.register(email, password, fullName, phoneNumber);
            redirectAttributes.addFlashAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
            return "redirect:/login";
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/register";
        }
    }

    @GetMapping("/profile")
    public String profile(@RequestParam(defaultValue = "info") String tab, Model model) {
        User user = sessionHelper.getCurrentUser();
        if (user == null)
            return "redirect:/login";
        var orders = orderRepository.findByCustomerIdOrderByCreatedAtDesc(user.getId());
        var appointments = appointmentRepository.findByCustomerIdOrderByCreatedAtDesc(user.getId());
        var myPets = petRepository.findByOwnerId(user.getId());
        var myContacts = contactRepository.findByEmailOrderByCreatedAtDesc(user.getEmail());
        model.addAttribute("currentUser", user);
        model.addAttribute("activeTab", tab);
        model.addAttribute("orders", orders);
        model.addAttribute("appointments", appointments);
        model.addAttribute("myPets", myPets);
        model.addAttribute("myContacts", myContacts);
        model.addAttribute("orderCount", orders.size());
        model.addAttribute("appointmentCount", appointments.size());
        model.addAttribute("petCount", myPets.size());
        return "profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@RequestParam String fullName,
            @RequestParam(required = false) String phoneNumber,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String dateOfBirth,
            @RequestParam(required = false) String addressStreet,
            @RequestParam(required = false) String addressWard,
            @RequestParam(required = false) String addressDistrict,
            @RequestParam(required = false) String addressCity,
            RedirectAttributes redirectAttributes) {
        User user = sessionHelper.getCurrentUser();
        if (user == null)
            return "redirect:/login";
        user.setFullName(fullName);
        user.setPhoneNumber(phoneNumber);
        user.setGender(gender);
        user.setDateOfBirth(dateOfBirth);
        user.setAddressStreet(addressStreet);
        user.setAddressWard(addressWard);
        user.setAddressDistrict(addressDistrict);
        user.setAddressCity(addressCity);
        userService.save(user);
        redirectAttributes.addFlashAttribute("success", "Cập nhật thành công");
        return "redirect:/profile";
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestParam String currentPassword,
            @RequestParam String newPassword,
            RedirectAttributes redirectAttributes) {
        User user = sessionHelper.getCurrentUser();
        if (user == null)
            return "redirect:/login";
        if (!userService.checkPassword(user, currentPassword)) {
            redirectAttributes.addFlashAttribute("error", "Mật khẩu hiện tại không đúng");
            return "redirect:/profile";
        }
        userService.changePassword(user, newPassword);
        redirectAttributes.addFlashAttribute("success", "Đổi mật khẩu thành công");
        return "redirect:/profile";
    }

    @PostMapping("/profile/avatar")
    public String uploadAvatar(@RequestParam("avatar") MultipartFile avatar,
            RedirectAttributes redirectAttributes) {
        User user = sessionHelper.getCurrentUser();
        if (user == null)
            return "redirect:/login";
        if (avatar == null || avatar.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Vui lòng chọn ảnh");
            return "redirect:/profile";
        }
        String contentType = avatar.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            redirectAttributes.addFlashAttribute("error", "File phải là hình ảnh");
            return "redirect:/profile";
        }
        if (avatar.getSize() > 5 * 1024 * 1024) {
            redirectAttributes.addFlashAttribute("error", "Ảnh không được vượt quá 5MB");
            return "redirect:/profile";
        }
        String oldAvatar = user.getAvatarUrl();
        String newUrl = fileStorageService.store(avatar, "avatars");
        user.setAvatarUrl(newUrl);
        userService.save(user);
        if (oldAvatar != null && !oldAvatar.isBlank()) {
            fileStorageService.delete(oldAvatar);
        }
        redirectAttributes.addFlashAttribute("success", "Cập nhật ảnh đại diện thành công");
        return "redirect:/profile";
    }
}
