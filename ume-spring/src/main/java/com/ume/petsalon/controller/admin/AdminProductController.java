package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Brand;
import com.ume.petsalon.entity.Category;
import com.ume.petsalon.entity.Product;
import com.ume.petsalon.repository.BrandRepository;
import com.ume.petsalon.repository.CategoryRepository;
import com.ume.petsalon.service.ProductService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/products")
public class AdminProductController {
    private final ProductService productService;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final SessionHelper sessionHelper;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String keyword,
            Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Page<Product> productPage = productService.search(null, null, keyword,
                PageRequest.of(page, size, Sort.by("createdAt").descending()));
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("page", productPage);
        model.addAttribute("keyword", keyword);
        return "admin/products";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryRepository.findByIsActiveTrue());
        model.addAttribute("brands", brandRepository.findByIsActiveTrue());
        return "admin/product-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Product product,
            @RequestParam(required = false) MultipartFile image,
            RedirectAttributes redirectAttrs) {
        productService.save(product, image);
        redirectAttrs.addFlashAttribute("success", "Thêm sản phẩm thành công!");
        return "redirect:/admin/products";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Product product = productService.findById(id)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryRepository.findByIsActiveTrue());
        model.addAttribute("brands", brandRepository.findByIsActiveTrue());
        return "admin/product-form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
            @ModelAttribute Product product,
            @RequestParam(required = false) MultipartFile image,
            RedirectAttributes redirectAttrs) {
        Product existing = productService.findById(id).orElseThrow();
        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setShortDescription(product.getShortDescription());
        existing.setPrice(product.getPrice());
        existing.setOriginalPrice(product.getOriginalPrice());
        existing.setStockQuantity(product.getStockQuantity());
        existing.setCategory(product.getCategory());
        existing.setBrand(product.getBrand());
        existing.setFeatured(product.isFeatured());
        existing.setActive(product.isActive());
        existing.setSku(product.getSku());
        productService.save(existing, image);
        redirectAttrs.addFlashAttribute("success", "Cập nhật sản phẩm thành công!");
        return "redirect:/admin/products";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        productService.deleteById(id);
        redirectAttrs.addFlashAttribute("success", "Xóa sản phẩm thành công!");
        return "redirect:/admin/products";
    }
}
