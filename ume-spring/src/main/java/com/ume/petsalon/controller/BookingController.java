package com.ume.petsalon.controller;

import com.ume.petsalon.entity.*;
import com.ume.petsalon.repository.*;
import com.ume.petsalon.service.AppointmentService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/booking")
public class BookingController {
    private final ServiceRepository serviceRepository;
    private final ServiceCategoryRepository serviceCategoryRepository;
    private final StaffRepository staffRepository;
    private final PetRepository petRepository;
    private final AppointmentService appointmentService;
    private final SessionHelper sessionHelper;

    @GetMapping
    public String bookingPage(Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);
        model.addAttribute("services", serviceRepository.findByIsActiveTrue());
        model.addAttribute("categories", serviceCategoryRepository.findByIsActiveTrue());
        model.addAttribute("staffList", staffRepository.findByStatus(Staff.StaffStatus.ACTIVE));
        model.addAttribute("pets", petRepository.findByOwnerId(user.getId()));
        return "booking";
    }

    @PostMapping
    public String createBooking(@RequestParam(required = false) List<Long> serviceIds,
            @RequestParam(required = false) Long staffId,
            @RequestParam(required = false) Long petId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate appointmentDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime,
            @RequestParam(required = false) String notes,
            RedirectAttributes redirectAttrs) {
        User user = sessionHelper.getCurrentUser();
        if (serviceIds == null || serviceIds.isEmpty()) {
            redirectAttrs.addFlashAttribute("error", "Vui lòng chọn ít nhất 1 dịch vụ trước khi đặt lịch.");
            return "redirect:/booking";
        }

        Staff staff = staffId != null ? staffRepository.findById(staffId).orElse(null) : null;
        Pet pet = petId != null ? petRepository.findById(petId).orElse(null) : null;

        List<ServiceEntity> services = new ArrayList<>();
        for (Long sid : serviceIds) {
            serviceRepository.findById(sid).ifPresent(services::add);
        }

        Appointment appointment = appointmentService.create(user, staff, pet,
                appointmentDate, startTime, services, notes);

        redirectAttrs.addFlashAttribute("success", "Đặt lịch thành công! Mã: " + appointment.getAppointmentCode());
        return "redirect:/my-appointments";
    }
}
