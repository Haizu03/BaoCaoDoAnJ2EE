package com.ume.petsalon.service;

import com.ume.petsalon.entity.*;
import com.ume.petsalon.repository.OrderRepository;
import com.ume.petsalon.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    private User customer;
    private Order order;

    @BeforeEach
    void setUp() {
        customer = User.builder()
                .id(1L)
                .email("test@example.com")
                .fullName("Nguyen Van A")
                .build();

        order = Order.builder()
                .id(1L)
                .orderCode("ORD123")
                .customer(customer)
                .subtotal(new BigDecimal("300000"))
                .shippingFee(new BigDecimal("30000"))
                .totalAmount(new BigDecimal("330000"))
                .status(Order.OrderStatus.PENDING)
                .items(new ArrayList<>())
                .build();
    }

    @Test
    void findByCustomerId_shouldReturnOrders() {
        when(orderRepository.findByCustomerIdOrderByCreatedAtDesc(1L)).thenReturn(List.of(order));

        List<Order> result = orderService.findByCustomerId(1L);

        assertEquals(1, result.size());
        assertEquals("ORD123", result.get(0).getOrderCode());
    }

    @Test
    void findById_shouldReturnOrder() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        Optional<Order> result = orderService.findById(1L);

        assertTrue(result.isPresent());
    }

    @Test
    void findAll_shouldReturnAllOrders() {
        when(orderRepository.findAll()).thenReturn(List.of(order));

        List<Order> result = orderService.findAll();

        assertEquals(1, result.size());
    }

    @Test
    void findRecent_shouldReturnRecentOrders() {
        when(orderRepository.findTop10ByOrderByCreatedAtDesc()).thenReturn(List.of(order));

        List<Order> result = orderService.findRecent();

        assertEquals(1, result.size());
    }

    @Test
    void createOrder_shouldCalculateTotalsAndSave() {
        OrderItem item = new OrderItem();
        item.setUnitPrice(new BigDecimal("100000"));
        item.setQuantity(3);
        List<OrderItem> items = new ArrayList<>(List.of(item));

        when(orderRepository.save(any(Order.class))).thenAnswer(inv -> {
            Order o = inv.getArgument(0);
            o.setId(1L);
            return o;
        });

        Order result = orderService.createOrder(customer, items, "COD",
                "Nguyen Van A", "0901234567", "123 Street", "Ward 1",
                "District 1", "HCM", "Giao nhanh",
                new BigDecimal("30000"), new BigDecimal("500000"), BigDecimal.ZERO);

        assertNotNull(result);
        assertEquals(new BigDecimal("300000"), result.getSubtotal());
        assertEquals(new BigDecimal("30000"), result.getShippingFee());
        assertEquals(new BigDecimal("330000"), result.getTotalAmount());
    }

    @Test
    void createOrder_freeShippingOver500k() {
        OrderItem item = new OrderItem();
        item.setUnitPrice(new BigDecimal("600000"));
        item.setQuantity(1);
        List<OrderItem> items = new ArrayList<>(List.of(item));

        when(orderRepository.save(any(Order.class))).thenAnswer(inv -> {
            Order o = inv.getArgument(0);
            o.setId(1L);
            return o;
        });

        Order result = orderService.createOrder(customer, items, "COD",
                "Nguyen Van A", "0901234567", "123 Street", "Ward 1",
                "District 1", "HCM", null,
                new BigDecimal("30000"), new BigDecimal("500000"), BigDecimal.ZERO);

        assertEquals(BigDecimal.ZERO, result.getShippingFee());
        assertEquals(new BigDecimal("600000"), result.getTotalAmount());
    }

    @Test
    void updateStatus_shouldUpdateAndSave() {
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        Order result = orderService.updateStatus(1L, Order.OrderStatus.CONFIRMED, null);

        assertEquals(Order.OrderStatus.CONFIRMED, result.getStatus());
    }

    @Test
    void updateStatus_cancelledShouldRestoreStock() {
        Product product = Product.builder().id(1L).stockQuantity(10).build();
        OrderItem item = new OrderItem();
        item.setProduct(product);
        item.setQuantity(2);
        order.setItems(List.of(item));

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
        when(orderRepository.save(any(Order.class))).thenReturn(order);

        orderService.updateStatus(1L, Order.OrderStatus.CANCELLED, "Hết hàng");

        assertEquals(12, product.getStockQuantity());
        verify(productRepository).save(product);
    }

    @Test
    void updateStatus_shouldThrowWhenNotFound() {
        when(orderRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> orderService.updateStatus(999L, Order.OrderStatus.CONFIRMED, null));
    }

    @Test
    void deleteById_shouldCallRepository() {
        orderService.deleteById(1L);

        verify(orderRepository).deleteById(1L);
    }

    @Test
    void countByStatus_shouldReturnCount() {
        when(orderRepository.countByStatus(Order.OrderStatus.PENDING)).thenReturn(3L);

        assertEquals(3L, orderService.countByStatus(Order.OrderStatus.PENDING));
    }
}
