package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Order;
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
@RequestMapping("/admin/orders")
public class AdminOrderController {
    private final OrderService orderService;
    private final SessionHelper sessionHelper;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        List<Order> orders = orderService.findAll();
        model.addAttribute("orders", orders);
        return "admin/orders";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Order order = orderService.findById(id)
                .orElseThrow(() -> new RuntimeException("Đơn hàng không tồn tại"));
        model.addAttribute("order", order);
        return "admin/order-detail";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String cancelReason,
            RedirectAttributes redirectAttrs) {
        Order.OrderStatus orderStatus = Order.OrderStatus.valueOf(status);
        orderService.updateStatus(id, orderStatus, cancelReason);
        redirectAttrs.addFlashAttribute("success", "Cập nhật trạng thái đơn hàng thành công!");
        return "redirect:/admin/orders/" + id;
    }

    @PostMapping("/{id}/payment-status")
    public String updatePaymentStatus(@PathVariable Long id,
            @RequestParam String paymentStatus,
            RedirectAttributes redirectAttrs) {
        Order.PaymentStatus ps = Order.PaymentStatus.valueOf(paymentStatus);
        orderService.updatePaymentStatus(id, ps);
        redirectAttrs.addFlashAttribute("success", "Cập nhật trạng thái thanh toán thành công!");
        return "redirect:/admin/orders/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        orderService.deleteById(id);
        redirectAttrs.addFlashAttribute("success", "Xóa đơn hàng thành công!");
        return "redirect:/admin/orders";
    }
}
