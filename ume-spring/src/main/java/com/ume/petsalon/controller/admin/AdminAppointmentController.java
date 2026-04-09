package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Appointment;
import com.ume.petsalon.repository.AppointmentRepository;
import com.ume.petsalon.service.AppointmentService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/appointments")
public class AdminAppointmentController {
    private final AppointmentService appointmentService;
    private final AppointmentRepository appointmentRepository;
    private final SessionHelper sessionHelper;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        List<Appointment> appointments = appointmentRepository.findAllByOrderByCreatedAtDesc();
        model.addAttribute("appointments", appointments);
        long pendingCount = appointmentRepository.countByStatus(Appointment.AppointmentStatus.PENDING);
        model.addAttribute("pendingAppointmentCount", pendingCount);
        return "admin/appointments";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Appointment appointment = appointmentRepository.findWithDetailsById(id)
                .orElseThrow(() -> new RuntimeException("Lịch hẹn không tồn tại"));
        model.addAttribute("appointment", appointment);
        return "admin/appointment-detail";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String cancelReason,
            RedirectAttributes redirectAttrs) {
        Appointment.AppointmentStatus aptStatus = Appointment.AppointmentStatus.valueOf(status);
        appointmentService.updateStatus(id, aptStatus, cancelReason);
        redirectAttrs.addFlashAttribute("success", "Cập nhật trạng thái lịch hẹn thành công!");
        return "redirect:/admin/appointments/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        appointmentService.deleteById(id);
        redirectAttrs.addFlashAttribute("success", "Xóa lịch hẹn thành công!");
        return "redirect:/admin/appointments";
    }
}
