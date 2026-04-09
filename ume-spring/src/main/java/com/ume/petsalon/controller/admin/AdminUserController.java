package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.User;
import com.ume.petsalon.repository.AppointmentRepository;
import com.ume.petsalon.repository.OrderRepository;
import com.ume.petsalon.repository.UserRepository;
import com.ume.petsalon.service.SessionHelper;
import com.ume.petsalon.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/users")
public class AdminUserController {
    private final UserService userService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final AppointmentRepository appointmentRepository;
    private final SessionHelper sessionHelper;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String list(@RequestParam(required = false) String search,
            @RequestParam(required = false) String role,
            Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());

        List<User> allUsers = userService.findAll();

        // Filter by role
        if (role != null && !role.isEmpty()) {
            User.Role filterRole = User.Role.valueOf(role);
            allUsers = allUsers.stream()
                    .filter(u -> u.getRole() == filterRole)
                    .collect(Collectors.toList());
        }

        // Filter by search
        if (search != null && !search.trim().isEmpty()) {
            String q = search.trim().toLowerCase();
            allUsers = allUsers.stream()
                    .filter(u -> (u.getFullName() != null && u.getFullName().toLowerCase().contains(q))
                            || (u.getEmail() != null && u.getEmail().toLowerCase().contains(q))
                            || (u.getPhoneNumber() != null && u.getPhoneNumber().contains(q)))
                    .collect(Collectors.toList());
        }

        model.addAttribute("users", allUsers);
        model.addAttribute("search", search);
        model.addAttribute("role", role);
        return "admin/users";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        User user = userService.findById(id)
                .orElseThrow(() -> new RuntimeException("Người dùng không tồn tại"));
        model.addAttribute("user", user);
        return "admin/user-detail";
    }

    // Form thêm tài khoản nhân viên
    @GetMapping("/add-staff")
    public String addStaffForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("staffUser", new User());
        return "admin/user-form";
    }

    // Xử lý thêm tài khoản nhân viên
    @PostMapping("/add-staff")
    public String addStaff(@RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String phoneNumber,
            @RequestParam String password,
            RedirectAttributes ra) {
        if (userRepository.existsByEmail(email)) {
            ra.addFlashAttribute("error", "Email đã tồn tại trong hệ thống!");
            return "redirect:/admin/users/add-staff";
        }
        User staff = User.builder()
                .fullName(fullName)
                .email(email)
                .phoneNumber(phoneNumber)
                .password(passwordEncoder.encode(password))
                .role(User.Role.STAFF)
                .isActive(true)
                .build();
        userRepository.save(staff);
        ra.addFlashAttribute("success", "Thêm tài khoản nhân viên thành công!");
        return "redirect:/admin/users";
    }

    // Form sửa tài khoản nhân viên
    @GetMapping("/edit/{id}")
    public String editStaffForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        User user = userService.findById(id).orElseThrow();
        // Không cho sửa tài khoản ADMIN
        if (user.getRole() == User.Role.ADMIN) {
            ra.addFlashAttribute("error", "Không thể chỉnh sửa tài khoản Admin!");
            return "redirect:/admin/users";
        }
        model.addAttribute("staffUser", user);
        return "admin/user-form";
    }

    // Xử lý cập nhật tài khoản nhân viên
    @PostMapping("/edit/{id}")
    public String editStaff(@PathVariable Long id,
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String phoneNumber,
            @RequestParam(required = false) String password,
            RedirectAttributes ra) {
        User user = userService.findById(id).orElseThrow();
        // Không cho sửa tài khoản ADMIN
        if (user.getRole() == User.Role.ADMIN) {
            ra.addFlashAttribute("error", "Không thể chỉnh sửa tài khoản Admin!");
            return "redirect:/admin/users";
        }
        // Kiểm tra email trùng (nếu email thay đổi)
        if (!user.getEmail().equals(email) && userRepository.existsByEmail(email)) {
            ra.addFlashAttribute("error", "Email đã tồn tại trong hệ thống!");
            return "redirect:/admin/users/edit/" + id;
        }
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        if (password != null && !password.trim().isEmpty()) {
            user.setPassword(passwordEncoder.encode(password));
        }
        userService.save(user);
        ra.addFlashAttribute("success", "Cập nhật tài khoản thành công!");
        return "redirect:/admin/users";
    }

    // Xóa tài khoản nhân viên
    @PostMapping("/delete/{id}")
    public String deleteStaff(@PathVariable Long id, RedirectAttributes ra) {
        User user = userService.findById(id).orElseThrow();
        // Không cho xóa tài khoản ADMIN
        if (user.getRole() == User.Role.ADMIN) {
            ra.addFlashAttribute("error", "Không thể xóa tài khoản Admin!");
            return "redirect:/admin/users";
        }
        boolean hasOrders = !orderRepository.findByCustomerIdOrderByCreatedAtDesc(id).isEmpty();
        boolean hasAppointments = !appointmentRepository.findByCustomerIdOrderByCreatedAtDesc(id).isEmpty();

        if (hasOrders || hasAppointments) {
            user.setActive(false);
            userService.save(user);
            ra.addFlashAttribute("success", "Tài khoản có dữ liệu liên quan nên đã được vô hiệu hóa thay vì xóa.");
            return "redirect:/admin/users";
        }

        userRepository.delete(user);
        ra.addFlashAttribute("success", "Đã xóa tài khoản!");
        return "redirect:/admin/users";
    }

    @PostMapping("/{id}/toggle-active")
    public String toggleActive(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        User user = userService.findById(id).orElseThrow();
        user.setActive(!user.isActive());
        userService.save(user);
        redirectAttrs.addFlashAttribute("success",
                user.isActive() ? "Đã kích hoạt tài khoản!" : "Đã vô hiệu hóa tài khoản!");
        return "redirect:/admin/users";
    }

    @PostMapping("/{id}/role")
    public String changeRole(@PathVariable Long id,
            @RequestParam String role,
            RedirectAttributes redirectAttrs) {
        User user = userService.findById(id).orElseThrow();
        user.setRole(User.Role.valueOf(role));
        userService.save(user);
        redirectAttrs.addFlashAttribute("success", "Đã thay đổi vai trò!");
        return "redirect:/admin/users/" + id;
    }
}
