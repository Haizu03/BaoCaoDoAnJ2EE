package com.ume.petsalon.controller;

import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.entity.ServiceCategory;
import com.ume.petsalon.entity.ServiceEntity;
import com.ume.petsalon.entity.Staff;
import com.ume.petsalon.repository.*;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ServiceController {
    private final ServiceRepository serviceRepository;
    private final ServiceCategoryRepository serviceCategoryRepository;
    private final StaffRepository staffRepository;
    private final ReviewRepository reviewRepository;
    private final SessionHelper sessionHelper;

    @GetMapping("/services")
    public String services(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        List<ServiceCategory> categories = serviceCategoryRepository.findByIsActiveTrue();
        List<ServiceEntity> services = serviceRepository.findByIsActiveTrue();
        List<ServiceEntity> featured = serviceRepository.findByIsFeaturedTrueAndIsActiveTrue();
        model.addAttribute("categories", categories);
        model.addAttribute("services", services);
        model.addAttribute("featuredServices", featured);
        return "services";
    }

    @GetMapping("/services/{id}")
    public String serviceDetail(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        ServiceEntity service = serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dịch vụ không tồn tại"));
        model.addAttribute("service", service);
        model.addAttribute("reviews", reviewRepository.findByServiceId(id));
        List<Staff> staffList = staffRepository.findByStatus(Staff.StaffStatus.ACTIVE);
        model.addAttribute("staffList", staffList);
        return "service-detail";
    }
}
