package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Review;
import com.ume.petsalon.repository.ReviewRepository;
import com.ume.petsalon.service.SessionHelper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/reviews")
public class AdminReviewController {

    private final ReviewRepository reviewRepository;
    private final SessionHelper sessionHelper;

    public AdminReviewController(ReviewRepository reviewRepository, SessionHelper sessionHelper) {
        this.reviewRepository = reviewRepository;
        this.sessionHelper = sessionHelper;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        Page<Review> reviews = reviewRepository.findAllByOrderByCreatedAtDesc(PageRequest.of(page, 20));
        model.addAttribute("reviews", reviews);
        return "admin/reviews";
    }

    @PostMapping("/{id}/toggle-approve")
    public String toggleApprove(@PathVariable Long id, RedirectAttributes ra) {
        Review review = reviewRepository.findById(id).orElseThrow();
        review.setApproved(!review.isApproved());
        reviewRepository.save(review);
        ra.addFlashAttribute("success", review.isApproved() ? "Đã duyệt đánh giá!" : "Đã ẩn đánh giá!");
        return "redirect:/admin/reviews";
    }

    @PostMapping("/{id}/reply")
    public String reply(@PathVariable Long id, @RequestParam String adminReply, RedirectAttributes ra) {
        Review review = reviewRepository.findById(id).orElseThrow();
        review.setAdminReply(adminReply);
        reviewRepository.save(review);
        ra.addFlashAttribute("success", "Đã trả lời đánh giá!");
        return "redirect:/admin/reviews";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        reviewRepository.deleteById(id);
        ra.addFlashAttribute("success", "Đã xóa đánh giá!");
        return "redirect:/admin/reviews";
    }
}
