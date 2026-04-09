package com.ume.petsalon.controller;

import com.ume.petsalon.entity.Brand;
import com.ume.petsalon.entity.Category;
import com.ume.petsalon.entity.Product;
import com.ume.petsalon.entity.Review;
import com.ume.petsalon.repository.*;
import com.ume.petsalon.service.ProductService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final ReviewRepository reviewRepository;
    private final SessionHelper sessionHelper;

    @GetMapping("/products")
    public String products(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(required = false) Long category,
            @RequestParam(required = false) Long brand,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "createdAt") String sort,
            Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());

        Sort sortBy = switch (sort) {
            case "price-asc" -> Sort.by("price").ascending();
            case "price-desc" -> Sort.by("price").descending();
            case "name" -> Sort.by("name").ascending();
            case "popular" -> Sort.by("soldCount").descending();
            default -> Sort.by("createdAt").descending();
        };

        Page<Product> productPage = productService.search(category, brand, keyword,
                PageRequest.of(page, size, sortBy));

        List<Category> categories = categoryRepository.findByIsActiveTrue();
        List<Brand> brands = brandRepository.findByIsActiveTrue();

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("page", productPage);
        model.addAttribute("categories", categories);
        model.addAttribute("brands", brands);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedBrand", brand);
        model.addAttribute("keyword", keyword);
        model.addAttribute("currentSort", sort);
        return "products";
    }

    @GetMapping("/products/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Product product = productService.findById(id)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));
        productService.incrementViewCount(product);

        List<Review> reviews = reviewRepository.findByProductId(id);

        model.addAttribute("product", product);
        model.addAttribute("reviews", reviews);
        return "product-detail";
    }
}
