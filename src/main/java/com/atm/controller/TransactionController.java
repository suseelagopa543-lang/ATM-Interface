package com.atm.controller;

import com.atm.entity.Transaction;
import com.atm.entity.User;
import com.atm.service.ATMService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/transaction")
public class TransactionController {

    private final ATMService atmService;

    public TransactionController(ATMService atmService) {
        this.atmService = atmService;
    }

    @GetMapping("/deposit/{accountNo}")
    public String showDepositPage(@PathVariable String accountNo, Model model) {
        model.addAttribute("accountNo", accountNo);
        return "deposit";
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam String accountNo,
                          @RequestParam double amount,
                          Model model) {
        double newBalance = atmService.deposit(accountNo, amount);
        if (newBalance < 0) {
            model.addAttribute("error", "Deposit failed: invalid account or amount");
            model.addAttribute("accountNo", accountNo);
            return "deposit";
        }

        // load user again so dashboard has the user object
        User user = atmService.getAccountDetails(accountNo);
        model.addAttribute("user", user);
        model.addAttribute("message", "Deposit successful.");
        return "dashboard";
        // alternatively use: return "redirect:/account/" + accountNo;
    }

    @GetMapping("/withdraw/{accountNo}")
    public String showWithdrawPage(@PathVariable String accountNo, Model model) {
        model.addAttribute("accountNo", accountNo);
        return "withdraw";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String accountNo,
                           @RequestParam double amount,
                           Model model) {
        double newBalance = atmService.withdraw(accountNo, amount);
        if (newBalance < 0) {
            model.addAttribute("error", "Insufficient balance or invalid account/amount");
            model.addAttribute("accountNo", accountNo);
            return "withdraw";
        }

        User user = atmService.getAccountDetails(accountNo);
        model.addAttribute("user", user);
        model.addAttribute("message", "Withdrawal successful.");
        return "dashboard";
        // or: return "redirect:/account/" + accountNo;
    }

    @GetMapping("/mini/{accountNo}")
    public String miniStatement(@PathVariable String accountNo, Model model) {
        List<Transaction> list = atmService.getMiniStatement(accountNo);
        model.addAttribute("transactions", list);
        model.addAttribute("accountNo", accountNo);
        return "miniStatement";
    }
}