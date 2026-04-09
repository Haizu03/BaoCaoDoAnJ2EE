package com.ume.petsalon.controller;

import com.ume.petsalon.entity.Appointment;
import com.ume.petsalon.entity.Order;
import com.ume.petsalon.entity.User;
import com.ume.petsalon.service.AppointmentService;
import com.ume.petsalon.service.OrderService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class OrderAppointmentController {
    private final OrderService orderService;
    private final AppointmentService appointmentService;
    private final SessionHelper sessionHelper;

    // ---- Orders ----
    @GetMapping("/my-orders")
    public String myOrders(Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);
        List<Order> orders = orderService.findByCustomerId(user.getId());
        model.addAttribute("orders", orders);
        return "my-orders";
    }

    @GetMapping("/my-orders/{id}")
    public String orderDetail(@PathVariable Long id, Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);
        Order order = orderService.findById(id)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại"));
        if (!order.getCustomer().getId().equals(user.getId())) {
            return "redirect:/my-orders";
        }
        model.addAttribute("order", order);
        return "order-detail";
    }

    @PostMapping("/my-orders/{id}/cancel")
    public String cancelOrder(@PathVariable Long id,
            @RequestParam(required = false) String reason,
            RedirectAttributes redirectAttrs) {
        User user = sessionHelper.getCurrentUser();
        Order order = orderService.findById(id).orElseThrow();
        if (!order.getCustomer().getId().equals(user.getId())) {
            return "redirect:/my-orders";
        }
        orderService.updateStatus(id, Order.OrderStatus.CANCELLED, reason);
        redirectAttrs.addFlashAttribute("success", "Đã hủy đơn hàng!");
        return "redirect:/my-orders";
    }

    // ---- Appointments ----
    @GetMapping("/my-appointments")
    public String myAppointments(Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);
        List<Appointment> appointments = appointmentService.findByCustomerId(user.getId());
        model.addAttribute("appointments", appointments);
        return "my-appointments";
    }

    @GetMapping("/my-appointments/{id}")
    public String appointmentDetail(@PathVariable Long id, Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);
        Appointment apt = appointmentService.findWithDetailsById(id)
                .orElseThrow(() -> new RuntimeException("Lịch hẹn không tồn tại"));
        if (!apt.getCustomer().getId().equals(user.getId())) {
            return "redirect:/my-appointments";
        }
        model.addAttribute("appointment", apt);
        return "appointment-detail";
    }

    @PostMapping("/my-appointments/{id}/cancel")
    public String cancelAppointment(@PathVariable Long id,
            @RequestParam(required = false) String reason,
            RedirectAttributes redirectAttrs) {
        User user = sessionHelper.getCurrentUser();
        Appointment apt = appointmentService.findById(id).orElseThrow();
        if (!apt.getCustomer().getId().equals(user.getId())) {
            return "redirect:/my-appointments";
        }
        appointmentService.updateStatus(id, Appointment.AppointmentStatus.CANCELLED, reason);
        redirectAttrs.addFlashAttribute("success", "Đã hủy lịch hẹn!");
        return "redirect:/my-appointments";
    }
}
