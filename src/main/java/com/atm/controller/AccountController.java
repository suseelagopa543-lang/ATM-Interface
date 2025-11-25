package com.atm.controller;

import com.atm.entity.User;
import com.atm.repository.UserRepository;
import com.atm.service.ATMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/account")
public class AccountController {
    private final ATMService atmService;
    @Autowired
    private  final UserRepository userRepo;

    public AccountController(ATMService atmService,UserRepository userRepo) {
        this.atmService = atmService;
        this.userRepo = userRepo;
    }

    @GetMapping("/{accountNo}")
    public String accountDetails(@PathVariable String accountNo, Model model) {
       User user = atmService.getAccountDetails(accountNo);
         model.addAttribute("user", user);
        return "accountDetails";
    }

    @GetMapping("/balance/{accountNo}")
    public String accountBalance(@PathVariable String accountNo, Model model) {
        User user = atmService.getAccountDetails(accountNo);
        model.addAttribute("balance", user.getBalance());
        return "accountBalance";
    }
    @PostMapping("/edit/single")
    public String editSingle(@RequestParam String accountNo, @RequestParam String field, @RequestParam String newValue, Model model) {
        atmService.editSingleField(accountNo, field, newValue);
        model.addAttribute("user", userRepo.findByAccountNo(accountNo));
        return "dashboard";
    }

    @PostMapping("/edit/all")
    public String editAll(@RequestParam String accountNo, User updatedData, Model model) {
        atmService.editAccountDetails(accountNo, updatedData);
        model.addAttribute("user", userRepo.findByAccountNo(accountNo));
        return "dashboard";
    }

    // inside your AccountController class
    @GetMapping("/editOptions/{accountNo}")
    public String editOptions(@PathVariable String accountNo, Model model) {
        model.addAttribute("accountNo", accountNo);
        return "editOptions";
    }
}
