package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Appointment;
import com.ume.petsalon.entity.Contact;
import com.ume.petsalon.entity.Order;
import com.ume.petsalon.repository.*;
import com.ume.petsalon.service.SessionHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/reports")
public class AdminReportController {

    private final OrderRepository orderRepository;
    private final AppointmentRepository appointmentRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PetRepository petRepository;
    private final ServiceRepository serviceRepository;
    private final StaffRepository staffRepository;
    private final ReviewRepository reviewRepository;
    private final PromotionRepository promotionRepository;
    private final ContactRepository contactRepository;
    private final SessionHelper sessionHelper;

    public AdminReportController(OrderRepository orderRepository, AppointmentRepository appointmentRepository,
            ProductRepository productRepository, UserRepository userRepository,
            PetRepository petRepository, ServiceRepository serviceRepository,
            StaffRepository staffRepository, ReviewRepository reviewRepository,
            PromotionRepository promotionRepository, ContactRepository contactRepository,
            SessionHelper sessionHelper) {
        this.orderRepository = orderRepository;
        this.appointmentRepository = appointmentRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.petRepository = petRepository;
        this.serviceRepository = serviceRepository;
        this.staffRepository = staffRepository;
        this.reviewRepository = reviewRepository;
        this.promotionRepository = promotionRepository;
        this.contactRepository = contactRepository;
        this.sessionHelper = sessionHelper;
    }

    @GetMapping
    public String reports(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());

        // Revenue
        model.addAttribute("totalRevenue", orderRepository.getTotalRevenue());

        // Counts
        model.addAttribute("totalOrders", orderRepository.count());
        model.addAttribute("totalAppointments", appointmentRepository.count());
        model.addAttribute("totalProducts", productRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("totalPets", petRepository.count());
        model.addAttribute("totalServices", serviceRepository.count());
        model.addAttribute("totalStaff", staffRepository.count());
        model.addAttribute("totalReviews", reviewRepository.count());
        model.addAttribute("totalPromotions", promotionRepository.count());
        model.addAttribute("totalContacts", contactRepository.count());

        // Order status breakdown
        model.addAttribute("ordPending", orderRepository.countByStatus(Order.OrderStatus.PENDING));
        model.addAttribute("ordConfirmed", orderRepository.countByStatus(Order.OrderStatus.CONFIRMED));
        model.addAttribute("ordProcessing", orderRepository.countByStatus(Order.OrderStatus.PROCESSING));
        model.addAttribute("ordShipping", orderRepository.countByStatus(Order.OrderStatus.SHIPPING));
        model.addAttribute("ordCompleted", orderRepository.countByStatus(Order.OrderStatus.COMPLETED));
        model.addAttribute("ordCancelled", orderRepository.countByStatus(Order.OrderStatus.CANCELLED));

        // Appointment status breakdown
        model.addAttribute("aptPending", appointmentRepository.countByStatus(Appointment.AppointmentStatus.PENDING));
        model.addAttribute("aptConfirmed",
                appointmentRepository.countByStatus(Appointment.AppointmentStatus.CONFIRMED));
        model.addAttribute("aptCompleted",
                appointmentRepository.countByStatus(Appointment.AppointmentStatus.COMPLETED));
        model.addAttribute("aptCancelled",
                appointmentRepository.countByStatus(Appointment.AppointmentStatus.CANCELLED));

        // Recent orders
        model.addAttribute("recentOrders", orderRepository.findTop10ByOrderByCreatedAtDesc());

        return "admin/reports";
    }
}
