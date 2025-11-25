package com.atm.controller;

import com.atm.entity.User;
import com.atm.service.ATMService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pin")
public class PinController {

    private final ATMService atmService;

    public PinController(ATMService atmService) {
        this.atmService = atmService;
    }

    @GetMapping("/change/{accountNo}")
    public String showChangePinPage(@PathVariable String accountNo, Model model) {
        model.addAttribute("accountNo", accountNo);
        return "changePin";
    }

    @PostMapping("/change")
    public String changePin(@RequestParam String accountNo,
                            @RequestParam String oldPin,
                            @RequestParam String newPin,
                            Model model) {
        boolean updated = atmService.changePin(accountNo, oldPin, newPin);
        if (updated) {
            User user = atmService.getAccountDetails(accountNo);
            model.addAttribute("user", user);
            model.addAttribute("message", "PIN changed successfully");
            return "dashboard";
        } else {
            model.addAttribute("error", "Old PIN is incorrect");
            model.addAttribute("accountNo", accountNo);
            return "changePin";
        }
    }
}
