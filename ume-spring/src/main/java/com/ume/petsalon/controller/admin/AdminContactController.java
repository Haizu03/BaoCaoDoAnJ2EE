package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Contact;
import com.ume.petsalon.repository.ContactRepository;
import com.ume.petsalon.service.SessionHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/contacts")
public class AdminContactController {

    private final ContactRepository contactRepository;
    private final SessionHelper sessionHelper;

    public AdminContactController(ContactRepository contactRepository, SessionHelper sessionHelper) {
        this.contactRepository = contactRepository;
        this.sessionHelper = sessionHelper;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("contacts", contactRepository.findAll());
        return "admin/contacts";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Contact contact = contactRepository.findById(id).orElseThrow();
        if (contact.getStatus() == Contact.ContactStatus.NEW) {
            contact.setStatus(Contact.ContactStatus.READ);
            contactRepository.save(contact);
        }
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("contact", contact);
        return "admin/contact-detail";
    }

    @PostMapping("/{id}/reply")
    public String reply(@PathVariable Long id, @RequestParam String adminNote, RedirectAttributes ra) {
        Contact contact = contactRepository.findById(id).orElseThrow();
        contact.setAdminNote(adminNote);
        contact.setStatus(Contact.ContactStatus.REPLIED);
        contactRepository.save(contact);
        ra.addFlashAttribute("success", "Đã trả lời liên hệ!");
        return "redirect:/admin/contacts/" + id;
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status, RedirectAttributes ra) {
        Contact contact = contactRepository.findById(id).orElseThrow();
        contact.setStatus(Contact.ContactStatus.valueOf(status));
        contactRepository.save(contact);
        ra.addFlashAttribute("success", "Đã cập nhật trạng thái!");
        return "redirect:/admin/contacts";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        contactRepository.deleteById(id);
        ra.addFlashAttribute("success", "Đã xóa liên hệ!");
        return "redirect:/admin/contacts";
    }
}
