package com.ume.petsalon.controller.admin;

import com.ume.petsalon.entity.Settings;
import com.ume.petsalon.repository.SettingsRepository;
import com.ume.petsalon.service.SessionHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Map;

@Controller
@RequestMapping("/admin/settings")
public class AdminSettingsController {

    private final SettingsRepository settingsRepository;
    private final SessionHelper sessionHelper;

    public AdminSettingsController(SettingsRepository settingsRepository, SessionHelper sessionHelper) {
        this.settingsRepository = settingsRepository;
        this.sessionHelper = sessionHelper;
    }

    @GetMapping
    public String settings(Model model) {
        model.addAttribute("currentUser", sessionHelper.getCurrentUser());
        model.addAttribute("settings", settingsRepository.findAll());

        // Load specific settings for form
        model.addAttribute("shopName", getSettingValue("shop_name", "UME Pet Salon"));
        model.addAttribute("shopPhone", getSettingValue("shop_phone", ""));
        model.addAttribute("shopEmail", getSettingValue("shop_email", ""));
        model.addAttribute("shopAddress", getSettingValue("shop_address", ""));
        model.addAttribute("shopFacebook", getSettingValue("shop_facebook", ""));
        model.addAttribute("shopZalo", getSettingValue("shop_zalo", ""));
        model.addAttribute("shopWorkingHours", getSettingValue("shop_working_hours", ""));

        // Payment settings
        model.addAttribute("paymentCod", getSettingValue("payment_cod", "true"));
        model.addAttribute("paymentBankTransfer", getSettingValue("payment_bank_transfer", "true"));
        model.addAttribute("paymentExpress", getSettingValue("payment_express", "false"));
        model.addAttribute("bankName", getSettingValue("bank_name", ""));
        model.addAttribute("bankAccount", getSettingValue("bank_account", ""));
        model.addAttribute("bankOwner", getSettingValue("bank_owner", ""));
        model.addAttribute("shippingFee", getSettingValue("shipping_fee", "30000"));
        model.addAttribute("freeShipMin", getSettingValue("free_ship_min", "500000"));
        model.addAttribute("expressShippingFee", getSettingValue("express_shipping_fee", "50000"));

        // Policies
        model.addAttribute("returnPolicy", getSettingValue("return_policy", ""));
        model.addAttribute("warrantyPolicy", getSettingValue("warranty_policy", ""));
        model.addAttribute("privacyPolicy", getSettingValue("privacy_policy", ""));
        model.addAttribute("termsOfService", getSettingValue("terms_of_service", ""));

        return "admin/settings";
    }

    @PostMapping
    public String save(@RequestParam Map<String, String> params, RedirectAttributes ra) {
        String[] keys = { "shop_name", "shop_phone", "shop_email", "shop_address",
                "shop_facebook", "shop_zalo", "shop_working_hours",
                "payment_cod", "payment_bank_transfer", "payment_express",
                "bank_name", "bank_account", "bank_owner",
                "shipping_fee", "free_ship_min", "express_shipping_fee",
                "return_policy", "warranty_policy", "privacy_policy", "terms_of_service" };

        // Handle checkboxes: if not present in params, set to "false"
        String[] checkboxKeys = { "payment_cod", "payment_bank_transfer", "payment_express" };
        for (String cbKey : checkboxKeys) {
            if (!params.containsKey(cbKey)) {
                params.put(cbKey, "false");
            }
        }

        for (String key : keys) {
            String value = params.get(key);
            if (value != null) {
                Settings setting = settingsRepository.findByKey(key)
                        .orElse(Settings.builder().key(key).build());
                setting.setValue(value);
                settingsRepository.save(setting);
            }
        }
        ra.addFlashAttribute("success", "Đã lưu cài đặt!");
        return "redirect:/admin/settings";
    }

    private String getSettingValue(String key, String defaultValue) {
        return settingsRepository.findByKey(key).map(Settings::getValue).orElse(defaultValue);
    }
}
