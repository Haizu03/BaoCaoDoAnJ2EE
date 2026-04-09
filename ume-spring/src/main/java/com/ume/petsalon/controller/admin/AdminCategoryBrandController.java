package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Category;
import com.ume.petsalon.entity.Brand;
import com.ume.petsalon.repository.BrandRepository;
import com.ume.petsalon.repository.CategoryRepository;
import com.ume.petsalon.service.FileStorageService;
import com.ume.petsalon.service.SessionHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminCategoryBrandController {
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final FileStorageService fileStorageService;
    private final SessionHelper sessionHelper;

    // ---- Categories ----
    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/categories";
    }

    @GetMapping("/categories/add")
    public String addCategoryForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("category", new Category());
        model.addAttribute("parentCategories", categoryRepository.findByParentCategoryIsNullAndIsActiveTrue());
        return "admin/category-form";
    }

    @PostMapping("/categories/add")
    public String addCategory(@ModelAttribute Category category,
            @RequestParam(required = false) Long parentId,
            RedirectAttributes redirectAttrs) {
        prepareCategory(category, parentId);
        categoryRepository.save(category);
        redirectAttrs.addFlashAttribute("success", "Thêm danh mục thành công!");
        return "redirect:/admin/categories";
    }

    @GetMapping("/categories/edit/{id}")
    public String editCategoryForm(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("category", categoryRepository.findById(id).orElseThrow());
        model.addAttribute("parentCategories", categoryRepository.findByParentCategoryIsNullAndIsActiveTrue());
        return "admin/category-form";
    }

    @PostMapping("/categories/edit/{id}")
    public String editCategory(@PathVariable Long id, @ModelAttribute Category category,
            @RequestParam(required = false) Long parentId,
            RedirectAttributes redirectAttrs) {
        Category existing = categoryRepository.findById(id).orElseThrow();
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());
        existing.setDisplayOrder(category.getDisplayOrder());
        existing.setActive(category.isActive());
        prepareCategory(existing, parentId);
        categoryRepository.save(existing);
        redirectAttrs.addFlashAttribute("success", "Cập nhật danh mục thành công!");
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        categoryRepository.deleteById(id);
        redirectAttrs.addFlashAttribute("success", "Xóa danh mục thành công!");
        return "redirect:/admin/categories";
    }

    // ---- Brands ----
    @GetMapping("/brands")
    public String brands(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("brands", brandRepository.findAll());
        return "admin/brands";
    }

    @GetMapping("/brands/add")
    public String addBrandForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("brand", new Brand());
        return "admin/brand-form";
    }

    @PostMapping("/brands/add")
    public String addBrand(@ModelAttribute Brand brand,
            @RequestParam(required = false) MultipartFile logoFile,
            RedirectAttributes redirectAttrs) {
        if (brand.getSlug() == null || brand.getSlug().isBlank()) {
            brand.setSlug(generateSlug(brand.getName()));
        }
        if (logoFile != null && !logoFile.isEmpty()) {
            brand.setLogoUrl(fileStorageService.store(logoFile, "brands"));
        }
        brandRepository.save(brand);
        redirectAttrs.addFlashAttribute("success", "Thêm thương hiệu thành công!");
        return "redirect:/admin/brands";
    }

    @GetMapping("/brands/{id}/edit")
    public String editBrandForm(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("brand", brandRepository.findById(id).orElseThrow());
        return "admin/brand-form";
    }

    @PostMapping("/brands/{id}/edit")
    public String editBrand(@PathVariable Long id,
            @ModelAttribute Brand brand,
            @RequestParam(required = false) MultipartFile logoFile,
            RedirectAttributes redirectAttrs) {
        Brand existing = brandRepository.findById(id).orElseThrow();
        existing.setName(brand.getName());
        existing.setDescription(brand.getDescription());
        existing.setActive(brand.isActive());
        if (brand.getSlug() != null && !brand.getSlug().isBlank()) {
            existing.setSlug(brand.getSlug());
        } else {
            existing.setSlug(generateSlug(brand.getName()));
        }
        if (logoFile != null && !logoFile.isEmpty()) {
            existing.setLogoUrl(fileStorageService.store(logoFile, "brands"));
        }
        brandRepository.save(existing);
        redirectAttrs.addFlashAttribute("success", "Cập nhật thương hiệu thành công!");
        return "redirect:/admin/brands";
    }

    @PostMapping("/brands/{id}/delete")
    public String deleteBrand(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        brandRepository.deleteById(id);
        redirectAttrs.addFlashAttribute("success", "Xóa thương hiệu thành công!");
        return "redirect:/admin/brands";
    }


    private void prepareCategory(Category category, Long parentId) {
        if (category.getSlug() == null || category.getSlug().isBlank()) {
            category.setSlug(generateSlug(category.getName()));
        }

        if (parentId != null) {
            Category parent = categoryRepository.findById(parentId).orElse(null);
            category.setParentCategory(parent);
        } else {
            category.setParentCategory(null);
        }

        if (category.getDisplayOrder() == null) {
            category.setDisplayOrder(0);
        }
    }

    private String generateSlug(String name) {
        return name.toLowerCase()
                .replaceAll("[àáạảãâầấậẩẫăằắặẳẵ]", "a")
                .replaceAll("[èéẹẻẽêềếệểễ]", "e")
                .replaceAll("[ìíịỉĩ]", "i")
                .replaceAll("[òóọỏõôồốộổỗơờớợởỡ]", "o")
                .replaceAll("[ùúụủũưừứựửữ]", "u")
                .replaceAll("[ỳýỵỷỹ]", "y")
                .replaceAll("[đ]", "d")
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("[\\s]+", "-")
                .replaceAll("-+", "-")
                .replaceAll("^-|-$", "");
    }
}
