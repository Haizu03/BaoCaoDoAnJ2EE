package com.ume.petsalon.controller;

import com.ume.petsalon.entity.Product;
import com.ume.petsalon.entity.Pet;
import com.ume.petsalon.entity.User;
import com.ume.petsalon.repository.ProductRepository;
import com.ume.petsalon.repository.PetRepository;
import com.ume.petsalon.service.SessionHelper;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {
    private final ProductRepository productRepository;
    private final PetRepository petRepository;
    private final SessionHelper sessionHelper;

    @GetMapping
    public String cart(HttpSession session, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Map<Long, Integer> cart = getCart(session);
        Map<Long, Integer> petCart = getPetCart(session);
        List<Map<String, Object>> cartItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : cart.entrySet()) {
            productRepository.findById(entry.getKey()).ifPresent(product -> {
                Map<String, Object> item = new HashMap<>();
                item.put("product", product);
                item.put("quantity", entry.getValue());
                item.put("subtotal", product.getPrice().multiply(BigDecimal.valueOf(entry.getValue())));
                item.put("type", "product");
                cartItems.add(item);
            });
        }

        for (Map.Entry<Long, Integer> entry : petCart.entrySet()) {
            petRepository.findById(entry.getKey()).ifPresent(pet -> {
                Map<String, Object> item = new HashMap<>();
                item.put("pet", pet);
                item.put("quantity", 1);
                item.put("subtotal", pet.getListingPrice() != null ? pet.getListingPrice() : BigDecimal.ZERO);
                item.put("type", "pet");
                cartItems.add(item);
            });
        }

        for (Map<String, Object> item : cartItems) {
            total = total.add((BigDecimal) item.get("subtotal"));
        }

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("cartTotal", total);
        int count = cart.values().stream().mapToInt(Integer::intValue).sum() + petCart.size();
        model.addAttribute("cartCount", count);
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam(required = false) Long productId,
            @RequestParam(required = false) Long petId,
            @RequestParam(defaultValue = "1") int quantity,
            HttpSession session,
            RedirectAttributes redirectAttrs) {
        if (petId != null) {
            Map<Long, Integer> petCart = getPetCart(session);
            petCart.put(petId, 1);
            session.setAttribute("petCart", petCart);
            redirectAttrs.addFlashAttribute("success", "Đã thêm thú cưng vào giỏ hàng!");
            return "redirect:/cart";
        }
        Map<Long, Integer> cart = getCart(session);
        cart.merge(productId, quantity, Integer::sum);
        session.setAttribute("cart", cart);
        redirectAttrs.addFlashAttribute("success", "Đã thêm vào giỏ hàng!");
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateCart(@RequestParam Long productId,
            @RequestParam int quantity,
            HttpSession session) {
        Map<Long, Integer> cart = getCart(session);
        if (quantity <= 0) {
            cart.remove(productId);
        } else {
            cart.put(productId, quantity);
        }
        session.setAttribute("cart", cart);
        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String removeFromCart(@RequestParam(required = false) Long productId,
            @RequestParam(required = false) Long petId,
            HttpSession session) {
        if (petId != null) {
            Map<Long, Integer> petCart = getPetCart(session);
            petCart.remove(petId);
            session.setAttribute("petCart", petCart);
        } else {
            Map<Long, Integer> cart = getCart(session);
            cart.remove(productId);
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart";
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getPetCart(HttpSession session) {
        Map<Long, Integer> petCart = (Map<Long, Integer>) session.getAttribute("petCart");
        if (petCart == null) {
            petCart = new LinkedHashMap<>();
            session.setAttribute("petCart", petCart);
        }
        return petCart;
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getCart(HttpSession session) {
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }
}
