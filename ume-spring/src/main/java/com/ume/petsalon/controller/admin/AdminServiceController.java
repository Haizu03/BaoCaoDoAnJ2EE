package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.ServiceCategory;
import com.ume.petsalon.entity.ServiceEntity;
import com.ume.petsalon.repository.ServiceCategoryRepository;
import com.ume.petsalon.repository.ServiceRepository;
import com.ume.petsalon.service.FileStorageService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/services")
public class AdminServiceController {
    private final ServiceRepository serviceRepository;
    private final ServiceCategoryRepository serviceCategoryRepository;
    private final FileStorageService fileStorageService;
    private final SessionHelper sessionHelper;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        List<ServiceEntity> services = serviceRepository.findAll();
        model.addAttribute("services", services);
        return "admin/services";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("service", new ServiceEntity());
        model.addAttribute("categories", serviceCategoryRepository.findByIsActiveTrue());
        return "admin/service-form";
    }

    @PostMapping("/add")
    public String add(@RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam java.math.BigDecimal price,
            @RequestParam(required = false, defaultValue = "30") Integer durationMinutes,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false, defaultValue = "false") boolean featured,
            @RequestParam(required = false, defaultValue = "false") boolean active,
            @RequestParam(required = false) MultipartFile image,
            RedirectAttributes redirectAttrs) {
        ServiceEntity service = new ServiceEntity();
        service.setName(name);
        service.setDescription(description);
        service.setPrice(price);
        service.setDurationMinutes(durationMinutes);
        if (categoryId != null) {
            service.setCategory(serviceCategoryRepository.findById(categoryId).orElse(null));
        }
        service.setFeatured(featured);
        service.setActive(active);
        if (image != null && !image.isEmpty()) {
            service.setImageUrl(fileStorageService.store(image, "services"));
        }
        serviceRepository.save(service);
        redirectAttrs.addFlashAttribute("success", "Thêm dịch vụ thành công!");
        return "redirect:/admin/services";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        ServiceEntity service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dịch vụ không tồn tại"));
        model.addAttribute("service", service);
        model.addAttribute("categories", serviceCategoryRepository.findByIsActiveTrue());
        return "admin/service-form";
    }

    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id,
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam java.math.BigDecimal price,
            @RequestParam(required = false, defaultValue = "30") Integer durationMinutes,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false, defaultValue = "false") boolean featured,
            @RequestParam(required = false, defaultValue = "false") boolean active,
            @RequestParam(required = false) MultipartFile image,
            RedirectAttributes redirectAttrs) {
        ServiceEntity existing = serviceRepository.findById(id).orElseThrow();
        existing.setName(name);
        existing.setDescription(description);
        existing.setPrice(price);
        existing.setDurationMinutes(durationMinutes);
        if (categoryId != null) {
            existing.setCategory(serviceCategoryRepository.findById(categoryId).orElse(null));
        } else {
            existing.setCategory(null);
        }
        existing.setFeatured(featured);
        existing.setActive(active);
        if (image != null && !image.isEmpty()) {
            existing.setImageUrl(fileStorageService.store(image, "services"));
        }
        serviceRepository.save(existing);
        redirectAttrs.addFlashAttribute("success", "Cập nhật dịch vụ thành công!");
        return "redirect:/admin/services";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        serviceRepository.deleteById(id);
        redirectAttrs.addFlashAttribute("success", "Xóa dịch vụ thành công!");
        return "redirect:/admin/services";
    }
}
