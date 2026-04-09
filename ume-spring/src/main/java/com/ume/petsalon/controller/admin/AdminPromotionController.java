package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Promotion;
import com.ume.petsalon.repository.PromotionRepository;
import com.ume.petsalon.service.SessionHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/promotions")
public class AdminPromotionController {

    private final PromotionRepository promotionRepository;
    private final SessionHelper sessionHelper;

    public AdminPromotionController(PromotionRepository promotionRepository, SessionHelper sessionHelper) {
        this.promotionRepository = promotionRepository;
        this.sessionHelper = sessionHelper;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("promotions", promotionRepository.findAll());
        return "admin/promotions";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("promotion", new Promotion());
        return "admin/promotion-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Promotion promotion, RedirectAttributes ra) {
        promotionRepository.save(promotion);
        ra.addFlashAttribute("success", "Thêm khuyến mãi thành công!");
        return "redirect:/admin/promotions";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("promotion", promotionRepository.findById(id).orElseThrow());
        return "admin/promotion-form";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute Promotion form, RedirectAttributes ra) {
        Promotion promo = promotionRepository.findById(id).orElseThrow();
        promo.setCode(form.getCode());
        promo.setDescription(form.getDescription());
        promo.setDiscountType(form.getDiscountType());
        promo.setDiscountValue(form.getDiscountValue());
        promo.setMinOrderAmount(form.getMinOrderAmount());
        promo.setMaxDiscount(form.getMaxDiscount());
        promo.setUsageLimit(form.getUsageLimit());
        promo.setStartDate(form.getStartDate());
        promo.setEndDate(form.getEndDate());
        promo.setActive(form.isActive());
        promotionRepository.save(promo);
        ra.addFlashAttribute("success", "Cập nhật khuyến mãi thành công!");
        return "redirect:/admin/promotions";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        promotionRepository.deleteById(id);
        ra.addFlashAttribute("success", "Đã xóa khuyến mãi!");
        return "redirect:/admin/promotions";
    }
}
