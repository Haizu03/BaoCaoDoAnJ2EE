package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Staff;
import com.ume.petsalon.entity.ServiceEntity;
import com.ume.petsalon.repository.StaffRepository;
import com.ume.petsalon.repository.ServiceRepository;
import com.ume.petsalon.service.FileStorageService;
import com.ume.petsalon.service.SessionHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin/staff")
public class AdminStaffController {

    private final StaffRepository staffRepository;
    private final ServiceRepository serviceRepository;
    private final FileStorageService fileStorageService;
    private final SessionHelper sessionHelper;

    public AdminStaffController(StaffRepository staffRepository, ServiceRepository serviceRepository,
            FileStorageService fileStorageService, SessionHelper sessionHelper) {
        this.staffRepository = staffRepository;
        this.serviceRepository = serviceRepository;
        this.fileStorageService = fileStorageService;
        this.sessionHelper = sessionHelper;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("staffList", staffRepository.findAll());
        return "admin/staff";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("staff", new Staff());
        model.addAttribute("services", serviceRepository.findByIsActiveTrue());
        return "admin/staff-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Staff staff,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(value = "serviceIds", required = false) List<Long> serviceIds,
            RedirectAttributes ra) {
        if (imageFile != null && !imageFile.isEmpty()) {
            staff.setAvatarUrl(fileStorageService.store(imageFile, "staff"));
        }
        if (serviceIds != null) {
            staff.setServices(serviceRepository.findAllById(serviceIds));
        }
        if (staff.getStaffCode() == null || staff.getStaffCode().isBlank()) {
            staff.setStaffCode("NV" + String.format("%04d", staffRepository.count() + 1));
        }
        staffRepository.save(staff);
        ra.addFlashAttribute("success", "Thêm nhân viên thành công!");
        return "redirect:/admin/staff";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("staff", staffRepository.findById(id).orElseThrow());
        model.addAttribute("services", serviceRepository.findByIsActiveTrue());
        return "admin/staff-form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute Staff staffForm,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(value = "serviceIds", required = false) List<Long> serviceIds,
            RedirectAttributes ra) {
        Staff staff = staffRepository.findById(id).orElseThrow();
        staff.setFullName(staffForm.getFullName());
        staff.setNickName(staffForm.getNickName());
        staff.setPosition(staffForm.getPosition());
        staff.setLevel(staffForm.getLevel());
        staff.setSpecialties(staffForm.getSpecialties());
        staff.setBio(staffForm.getBio());
        staff.setStatus(staffForm.getStatus());
        if (imageFile != null && !imageFile.isEmpty()) {
            staff.setAvatarUrl(fileStorageService.store(imageFile, "staff"));
        }
        if (serviceIds != null) {
            staff.setServices(serviceRepository.findAllById(serviceIds));
        } else {
            staff.getServices().clear();
        }
        staffRepository.save(staff);
        ra.addFlashAttribute("success", "Cập nhật nhân viên thành công!");
        return "redirect:/admin/staff";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        staffRepository.deleteById(id);
        ra.addFlashAttribute("success", "Đã xóa nhân viên!");
        return "redirect:/admin/staff";
    }
}
