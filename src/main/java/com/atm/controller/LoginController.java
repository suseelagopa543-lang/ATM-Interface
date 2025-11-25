package com.atm.controller;

import com.atm.entity.User;
import com.atm.service.ATMService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    private final ATMService atmService;

    public LoginController(ATMService atmService) {
        this.atmService = atmService;
    }

    // Show combined login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }


    // USER LOGIN
    @PostMapping("/user/login")
    public String userLogin(@RequestParam String accountNo,
                            @RequestParam String pin,
                            Model model) {

        User user = atmService.login(accountNo, pin);

        if (user == null) {
            model.addAttribute("userError", "Invalid account number or PIN");
            return "login";
        }

        model.addAttribute("user", user);
        return "dashboard";   // user dashboard page
    }


    // ADMIN LOGIN
    @PostMapping("/admin/login")
    public String adminLogin(@RequestParam String adminId,
                             @RequestParam String password,
                             Model model) {

        // For now: simple check
        if (adminId.equals("admin") && password.equals("admin123")) {
            return "adminDashboard";   // admin page (we can create next)
        }

        model.addAttribute("adminError", "Invalid admin credentials");
        return "login";
    }
}
