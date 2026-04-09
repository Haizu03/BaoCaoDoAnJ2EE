package com.ume.petsalon.controller;

import com.ume.petsalon.entity.OrderItem;
import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.entity.Product;
import com.ume.petsalon.entity.Promotion;
import com.ume.petsalon.entity.Settings;
import com.ume.petsalon.entity.User;
import com.ume.petsalon.repository.PetRepository;
import com.ume.petsalon.repository.ProductRepository;
import com.ume.petsalon.repository.PromotionRepository;
import com.ume.petsalon.repository.SettingsRepository;
import com.ume.petsalon.service.OrderService;
import com.ume.petsalon.service.SessionHelper;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/checkout")
public class CheckoutController {
    private final ProductRepository productRepository;
    private final PetRepository petRepository;
    private final OrderService orderService;
    private final SessionHelper sessionHelper;
    private final SettingsRepository settingsRepository;
    private final PromotionRepository promotionRepository;

    @GetMapping
    public String checkoutPage(HttpSession session, Model model) {
        User user = sessionHelper.getCurrentUser();
        model.addAttribute("currentUser", user);

        Map<Long, Integer> cart = getCart(session);
        Map<Long, Integer> petCart = getPetCart(session);
        if (cart.isEmpty() && petCart.isEmpty()) {
            return "redirect:/cart";
        }

        List<Map<String, Object>> cartItems = new ArrayList<>();
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Map.Entry<Long, Integer> entry : cart.entrySet()) {
            Optional<Product> opt = productRepository.findById(entry.getKey());
            if (opt.isPresent()) {
                Product p = opt.get();
                Map<String, Object> item = new HashMap<>();
                item.put("product", p);
                item.put("quantity", entry.getValue());
                item.put("type", "product");
                BigDecimal itemTotal = p.getPrice().multiply(BigDecimal.valueOf(entry.getValue()));
                item.put("subtotal", itemTotal);
                subtotal = subtotal.add(itemTotal);
                cartItems.add(item);
            }
        }
        for (Map.Entry<Long, Integer> entry : petCart.entrySet()) {
            petRepository.findById(entry.getKey()).ifPresent(pet -> {
                Map<String, Object> item = new HashMap<>();
                item.put("pet", pet);
                item.put("quantity", 1);
                item.put("type", "pet");
                BigDecimal petPrice = pet.getListingPrice() != null ? pet.getListingPrice() : BigDecimal.ZERO;
                item.put("subtotal", petPrice);
                cartItems.add(item);
            });
        }
        for (Map<String, Object> ci : cartItems) {
            if ("pet".equals(ci.get("type"))) {
                subtotal = subtotal.add((BigDecimal) ci.get("subtotal"));
            }
        }
        BigDecimal shippingFee = new BigDecimal(getSetting("shipping_fee", "30000"));
        BigDecimal freeShipMin = new BigDecimal(getSetting("free_ship_min", "500000"));
        BigDecimal expressShippingFee = new BigDecimal(getSetting("express_shipping_fee", "50000"));
        BigDecimal shipping = subtotal.compareTo(freeShipMin) < 0 ? shippingFee : BigDecimal.ZERO;

        // Payment & shipping settings
        boolean paymentCod = "true".equals(getSetting("payment_cod", "true"));
        boolean paymentBankTransfer = "true".equals(getSetting("payment_bank_transfer", "true"));
        boolean paymentExpress = "true".equals(getSetting("payment_express", "false"));

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("shipping", shipping);
        model.addAttribute("total", subtotal.add(shipping));
        model.addAttribute("shippingFee", shippingFee);
        model.addAttribute("freeShipMin", freeShipMin);
        model.addAttribute("expressShippingFee", expressShippingFee);
        model.addAttribute("paymentCod", paymentCod);
        model.addAttribute("paymentBankTransfer", paymentBankTransfer);
        model.addAttribute("paymentExpress", paymentExpress);
        model.addAttribute("bankName", getSetting("bank_name", ""));
        model.addAttribute("bankAccount", getSetting("bank_account", ""));
        model.addAttribute("bankOwner", getSetting("bank_owner", ""));
        model.addAttribute("returnPolicy", getSetting("return_policy", ""));
        return "checkout";
    }

    @PostMapping("/apply-promo")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> applyPromo(@RequestBody Map<String, String> body, HttpSession session) {
        String code = body.getOrDefault("code", "").trim().toUpperCase();
        Map<String, Object> result = new HashMap<>();

        if (code.isEmpty()) {
            result.put("success", false);
            result.put("message", "Vui lòng nhập mã giảm giá");
            return ResponseEntity.ok(result);
        }

        Optional<Promotion> opt = promotionRepository.findByCode(code);
        if (opt.isEmpty()) {
            result.put("success", false);
            result.put("message", "Mã giảm giá không tồn tại");
            return ResponseEntity.ok(result);
        }

        Promotion promo = opt.get();
        if (!promo.isValid()) {
            result.put("success", false);
            result.put("message", "Mã giảm giá đã hết hạn hoặc đã hết lượt sử dụng");
            return ResponseEntity.ok(result);
        }

        // Calculate subtotal
        BigDecimal subtotal = calculateSubtotal(session);

        if (promo.getMinOrderAmount() != null && subtotal.compareTo(promo.getMinOrderAmount()) < 0) {
            result.put("success", false);
            result.put("message",
                    "Đơn hàng tối thiểu " + promo.getMinOrderAmount().toBigInteger() + "đ để sử dụng mã này");
            return ResponseEntity.ok(result);
        }

        BigDecimal discount;
        if (promo.getDiscountType() == Promotion.DiscountType.PERCENTAGE) {
            discount = subtotal.multiply(promo.getDiscountValue()).divide(BigDecimal.valueOf(100));
            if (promo.getMaxDiscount() != null && discount.compareTo(promo.getMaxDiscount()) > 0) {
                discount = promo.getMaxDiscount();
            }
        } else {
            discount = promo.getDiscountValue();
        }

        session.setAttribute("promoCode", code);
        session.setAttribute("promoDiscount", discount);

        result.put("success", true);
        result.put("message", "Áp dụng mã giảm giá thành công!");
        result.put("discount", discount);
        result.put("description", promo.getDescription());
        return ResponseEntity.ok(result);
    }

    @PostMapping("/remove-promo")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> removePromo(HttpSession session) {
        session.removeAttribute("promoCode");
        session.removeAttribute("promoDiscount");
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        return ResponseEntity.ok(result);
    }

    private BigDecimal calculateSubtotal(HttpSession session) {
        Map<Long, Integer> cart = getCart(session);
        Map<Long, Integer> petCart = getPetCart(session);
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Map.Entry<Long, Integer> entry : cart.entrySet()) {
            Optional<Product> opt = productRepository.findById(entry.getKey());
            if (opt.isPresent()) {
                subtotal = subtotal.add(opt.get().getPrice().multiply(BigDecimal.valueOf(entry.getValue())));
            }
        }
        for (Map.Entry<Long, Integer> entry : petCart.entrySet()) {
            Optional<Pet> opt = petRepository.findById(entry.getKey());
            if (opt.isPresent() && opt.get().getListingPrice() != null) {
                subtotal = subtotal.add(opt.get().getListingPrice());
            }
        }
        return subtotal;
    }

    @PostMapping
    public String placeOrder(@RequestParam String fullName,
            @RequestParam String phone,
            @RequestParam String address,
            @RequestParam String ward,
            @RequestParam String district,
            @RequestParam String city,
            @RequestParam(defaultValue = "COD") String paymentMethod,
            @RequestParam(required = false) String notes,
            @RequestParam(required = false) String promoCode,
            HttpSession session,
            RedirectAttributes redirectAttrs) {
        User user = sessionHelper.getCurrentUser();
        Map<Long, Integer> cart = getCart(session);
        Map<Long, Integer> petCart = getPetCart(session);
        if (cart.isEmpty() && petCart.isEmpty()) {
            return "redirect:/cart";
        }

        List<OrderItem> items = new ArrayList<>();
        for (Map.Entry<Long, Integer> entry : cart.entrySet()) {
            productRepository.findById(entry.getKey()).ifPresent(product -> {
                OrderItem item = new OrderItem();
                item.setProduct(product);
                item.setProductName(product.getName());
                item.setProductImage(product.getImageUrl());
                item.setQuantity(entry.getValue());
                item.setUnitPrice(product.getPrice());
                item.setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(entry.getValue())));
                item.setItemType("product");
                items.add(item);
            });
        }
        for (Map.Entry<Long, Integer> entry : petCart.entrySet()) {
            petRepository.findById(entry.getKey()).ifPresent(pet -> {
                OrderItem item = new OrderItem();
                item.setPet(pet);
                item.setProductName(pet.getName() + " ("
                        + (pet.getListingType().name().equals("SALE") ? "Mua" : "Nhận nuôi") + ")");
                item.setProductImage(pet.getImageUrl());
                item.setQuantity(1);
                BigDecimal petPrice = pet.getListingPrice() != null ? pet.getListingPrice() : BigDecimal.ZERO;
                item.setUnitPrice(petPrice);
                item.setTotalPrice(petPrice);
                item.setItemType("pet");
                items.add(item);
            });
        }

        BigDecimal shippingFee = new BigDecimal(getSetting("shipping_fee", "30000"));
        BigDecimal freeShipMin = new BigDecimal(getSetting("free_ship_min", "500000"));

        // Handle promo code discount
        BigDecimal discount = BigDecimal.ZERO;
        String appliedPromoCode = (String) session.getAttribute("promoCode");
        BigDecimal sessionDiscount = (BigDecimal) session.getAttribute("promoDiscount");
        if (appliedPromoCode != null && sessionDiscount != null) {
            discount = sessionDiscount;
            // Increment usage count
            promotionRepository.findByCode(appliedPromoCode).ifPresent(promo -> {
                promo.setUsedCount(promo.getUsedCount() + 1);
                promotionRepository.save(promo);
            });
        }

        var order = orderService.createOrder(user, items, paymentMethod,
                fullName, phone, address, ward, district, city, notes,
                shippingFee, freeShipMin, discount);

        session.removeAttribute("cart");
        session.removeAttribute("petCart");
        session.removeAttribute("promoCode");
        session.removeAttribute("promoDiscount");
        redirectAttrs.addFlashAttribute("success", "Đặt hàng thành công! Mã đơn: " + order.getOrderCode());
        return "redirect:/my-orders";
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getCart(HttpSession session) {
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute("cart");
        return cart != null ? cart : new LinkedHashMap<>();
    }

    private String getSetting(String key, String defaultValue) {
        return settingsRepository.findByKey(key).map(Settings::getValue).orElse(defaultValue);
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getPetCart(HttpSession session) {
        Map<Long, Integer> petCart = (Map<Long, Integer>) session.getAttribute("petCart");
        return petCart != null ? petCart : new LinkedHashMap<>();
    }
}
