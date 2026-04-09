package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Appointment;
import com.ume.petsalon.entity.Order;
import com.ume.petsalon.entity.Staff;
import com.ume.petsalon.entity.User;
import com.ume.petsalon.repository.AppointmentRepository;
import com.ume.petsalon.repository.ContactRepository;
import com.ume.petsalon.repository.OrderRepository;
import com.ume.petsalon.repository.ServiceRepository;
import com.ume.petsalon.repository.ProductRepository;
import com.ume.petsalon.repository.StaffRepository;
import com.ume.petsalon.repository.UserRepository;
import com.ume.petsalon.service.OrderService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminDashboardController {
    private final UserRepository userRepository;
    private final OrderService orderService;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final ServiceRepository serviceRepository;
    private final StaffRepository staffRepository;
    private final AppointmentRepository appointmentRepository;
    private final ContactRepository contactRepository;
    private final SessionHelper sessionHelper;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());

        // Stats
        long totalCustomers = userRepository.countByRole(User.Role.CUSTOMER);
        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("totalProducts", productRepository.count());
        model.addAttribute("totalServices", serviceRepository.findByIsActiveTrue().size());
        List<Staff> activeStaffList = staffRepository.findByStatus(Staff.StaffStatus.ACTIVE);
        model.addAttribute("activeStaff", activeStaffList.size());

        // Appointments
        long pendingApts = appointmentRepository.countByStatus(Appointment.AppointmentStatus.PENDING);
        long thisMonthApts = appointmentRepository.findAll().stream()
                .filter(a -> a.getAppointmentDate() != null
                        && a.getAppointmentDate().getMonth() == LocalDate.now().getMonth()
                        && a.getAppointmentDate().getYear() == LocalDate.now().getYear())
                .count();
        model.addAttribute("pendingAppointmentCount", pendingApts);
        model.addAttribute("monthlyAppointments", thisMonthApts);

        // Today's appointments
        List<Appointment> todayAppointments = appointmentRepository
                .findByAppointmentDateOrderByStartTimeAsc(LocalDate.now());
        model.addAttribute("todayAppointments", todayAppointments);

        // Orders
        var recentOrders = orderRepository.findTop10ByOrderByCreatedAtDesc();
        model.addAttribute("recentOrders", recentOrders);

        // Order status counts for donut chart
        model.addAttribute("ordPending", orderRepository.countByStatus(Order.OrderStatus.PENDING));
        model.addAttribute("ordConfirmed", orderRepository.countByStatus(Order.OrderStatus.CONFIRMED));
        model.addAttribute("ordProcessing", orderRepository.countByStatus(Order.OrderStatus.PROCESSING));
        model.addAttribute("ordShipping", orderRepository.countByStatus(Order.OrderStatus.SHIPPING));
        model.addAttribute("ordCompleted", orderRepository.countByStatus(Order.OrderStatus.COMPLETED));
        model.addAttribute("ordCancelled", orderRepository.countByStatus(Order.OrderStatus.CANCELLED));

        // Contacts
        model.addAttribute("contactCount", contactRepository.count());

        // Revenue
        BigDecimal totalRevenue = orderService.getTotalRevenue();
        model.addAttribute("totalRevenue",
                totalRevenue != null ? totalRevenue : BigDecimal.ZERO);

        return "admin/dashboard";
    }
}
