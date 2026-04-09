package com.ume.petsalon.service;

import com.ume.petsalon.entity.*;
import com.ume.petsalon.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public List<Order> findByCustomerId(Long customerId) {
        return orderRepository.findByCustomerIdOrderByCreatedAtDesc(customerId);
    }

    public Optional<Order> findById(Long id) {
        return orderRepository.findWithDetailsById(id);
    }

    public List<Order> findAll() {
        return orderRepository.findAllWithDetails();
    }

    public List<Order> findRecent() {
        return orderRepository.findTop10ByOrderByCreatedAtDesc();
    }

    @Transactional
    public Order createOrder(User customer, List<OrderItem> items, String paymentMethod,
            String fullName, String phone, String address, String ward,
            String district, String city, String notes,
            BigDecimal shippingFee, BigDecimal freeShipMin, BigDecimal discount) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (OrderItem item : items) {
            item.setTotalPrice(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            subtotal = subtotal.add(item.getTotalPrice());
        }

        BigDecimal actualShipping = subtotal.compareTo(freeShipMin) >= 0
                ? BigDecimal.ZERO
                : shippingFee;

        BigDecimal actualDiscount = discount != null ? discount : BigDecimal.ZERO;
        BigDecimal total = subtotal.add(actualShipping).subtract(actualDiscount);
        if (total.compareTo(BigDecimal.ZERO) < 0)
            total = BigDecimal.ZERO;

        Order order = Order.builder()
                .customer(customer)
                .subtotal(subtotal)
                .shippingFee(actualShipping)
                .discount(actualDiscount)
                .totalAmount(total)
                .paymentMethod(paymentMethod)
                .shippingFullName(fullName)
                .shippingPhone(phone)
                .shippingAddress(address)
                .shippingWard(ward)
                .shippingDistrict(district)
                .shippingCity(city)
                .notes(notes)
                .build();

        Order saved = orderRepository.save(order);
        for (OrderItem item : items) {
            item.setOrder(saved);
        }
        saved.setItems(items);
        return orderRepository.save(saved);
    }

    @Transactional
    public Order updateStatus(Long id, Order.OrderStatus status, String cancelReason) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));
        order.setStatus(status);
        if (cancelReason != null)
            order.setCancelReason(cancelReason);

        // Restore stock if cancelled
        if (status == Order.OrderStatus.CANCELLED) {
            for (OrderItem item : order.getItems()) {
                if (item.getProduct() != null) {
                    Product p = item.getProduct();
                    p.setStockQuantity(p.getStockQuantity() + item.getQuantity());
                    productRepository.save(p);
                }
            }
        }
        return orderRepository.save(order);
    }

    public void deleteById(Long id) {
        orderRepository.deleteById(id);
    }

    @Transactional
    public Order updatePaymentStatus(Long id, Order.PaymentStatus paymentStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng"));
        order.setPaymentStatus(paymentStatus);
        return orderRepository.save(order);
    }

    public long countByStatus(Order.OrderStatus status) {
        return orderRepository.countByStatus(status);
    }

    public BigDecimal getTotalRevenue() {
        return orderRepository.getTotalRevenue();
    }
}
