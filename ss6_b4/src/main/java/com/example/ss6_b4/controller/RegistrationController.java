package com.example.ss6_b4.controller;

import com.example.ss6_b4.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class RegistrationController {

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "registration";
    }

    @PostMapping("/register")
    public String processForm(@ModelAttribute("user") User user, Model model) {
        boolean hasError = false;

        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            model.addAttribute("usernameError", "Tên không được để trống.");
            hasError = true;
        }

        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) {
            model.addAttribute("emailError", "Email không được để trống.");
            hasError = true;
        } else if (!user.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            model.addAttribute("emailError", "Email không hợp lệ.");
            hasError = true;
        }

        if (user.getPhoneNumber() == null || user.getPhoneNumber().trim().isEmpty()) {
            model.addAttribute("phoneError", "Số điện thoại không được để trống.");
            hasError = true;
        } else if (!user.getPhoneNumber().matches("^(0|\\+84)(3[2-9]|5[6|8|9]|7[0|6-9]|8[1-5]|9[0-9])[0-9]{7}$")) {
            model.addAttribute("phoneError", "Số điện thoại Việt Nam không hợp lệ.");
            hasError = true;
        }

        if (hasError) {
            return "registration";
        }

        model.addAttribute("successMessage", "Đăng ký thành công!");
        model.addAttribute("user", user);
        return "result";
    }
}

