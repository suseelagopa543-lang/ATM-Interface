package com.atm.service;

import com.atm.entity.Transaction;
import com.atm.entity.User;

import java.util.List;

public interface ATMService {
    User login(String username, String pin);

    User getAccountDetails(String accountNo);

    double deposit(String accountNo, double amount);

    double withdraw(String accountNo, double amount);

    boolean changePin(String accountNo, String oldPin, String newPin);

    List<Transaction> getMiniStatement(String accountNo);

    User editSingleField(String accountNo, String fieldName, String newValue);

    User editAccountDetails(String accountNo, User updated);

    double balanceEnquiry(String accountNo);


}
