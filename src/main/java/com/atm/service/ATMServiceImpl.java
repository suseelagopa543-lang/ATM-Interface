package com.atm.service;

import com.atm.entity.Transaction;
import com.atm.entity.User;
import com.atm.repository.TransactionRepository;
import com.atm.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ATMServiceImpl implements ATMService {
    private final UserRepository userRepo;
    private final TransactionRepository transRepo;

    public ATMServiceImpl(UserRepository userRepo, TransactionRepository transRepo) {
        this.userRepo = userRepo;
        this.transRepo = transRepo;
    }

    @Override
    public User login(String accountNo, String pin) {
        User user = userRepo.findByAccountNo(accountNo);
        if (user != null && user.getPin() != null && user.getPin().equals(pin)) {
            return user;
        }
        return null;
    }

    @Override
    public User getAccountDetails(String accountNo) {
        return userRepo.findByAccountNo(accountNo);
    }

    @Override
    @Transactional
    public double deposit(String accountNo, double amount) {
        if (amount <= 0) {
            return -1; // invalid amount
        }

        User user = userRepo.findByAccountNo(accountNo);
        if (user == null) {
            return -1; // account not found
        }

        // Ensure balance is not null
        if (user.getBalance() == null) {
            user.setBalance(0.0);
        }

        user.setBalance(user.getBalance() + amount);
        // save user first
        userRepo.save(user);

        Transaction t = new Transaction();
        t.setAmount(amount);
        t.setAccountNo(accountNo);
        t.setTransactionType("DEPOSIT");
        t.setTimestamp(LocalDateTime.now());
        transRepo.save(t);

        return user.getBalance();
    }

    @Override
    @Transactional
    public double withdraw(String accountNo, double amount) {
        if (amount <= 0) {
            return -1; // invalid amount
        }

        User user = userRepo.findByAccountNo(accountNo);
        if (user == null) {
            return -1; // account not found
        }

        if (user.getBalance() == null) {
            user.setBalance(0.0);
        }

        if (user.getBalance() < amount) {
            return -1; // insufficient
        }

        user.setBalance(user.getBalance() - amount);
        userRepo.save(user);

        Transaction t = new Transaction();
        t.setAmount(amount);
        t.setAccountNo(accountNo);
        t.setTransactionType("WITHDRAWAL");
        t.setTimestamp(LocalDateTime.now());
        transRepo.save(t);

        return user.getBalance();
    }
    @Override
    @Transactional
    public boolean changePin(String accountNo, String oldPin, String newPin) {
        User user = userRepo.findByAccountNo(accountNo);
        if (user != null && user.getPin().equals(oldPin)) {
            user.setPin(newPin);
            userRepo.save(user);
            return true;
        }
        return false;
    }

    @Override
    public List<Transaction> getMiniStatement(String accountNo) {
        return transRepo.findByAccountNo(accountNo);
    }


    @Override
    @Transactional
    public User editSingleField(String accountNo, String field, String newValue) {
        User user=userRepo.findByAccountNo(accountNo);
        if(user==null){
            throw new IllegalArgumentException("Account not found");
        }
        switch (field.toLowerCase()) {
            case "name":
                user.setName(newValue);
                break;
            case "phone":
                user.setPhone(newValue);
                break;
            case "email":
                user.setEmail(newValue);
                break;
            case "address":
                user.setAddress(newValue);
                break;
            default:
                throw new IllegalArgumentException("Invalid field name");
        }
        return userRepo.save(user);
    }
    @Override
    @Transactional
    public User editAccountDetails(String accountNo, User updated) {
        User user = userRepo.findByAccountNo(accountNo);
        if(user==null){
            throw new IllegalArgumentException("Account not found");
        }
        if(updated.getName()!=null && !updated.getName().isEmpty()){
            user.setName(updated.getName());
        }
        if(updated.getPhone()!=null && !updated.getPhone().isEmpty()){
            user.setPhone(updated.getPhone());
        }
        if(updated.getEmail()!=null && !updated.getEmail().isEmpty()){
            user.setEmail(updated.getEmail());
        }
        if(updated.getAddress()!=null && !updated.getAddress().isEmpty()){
            user.setAddress(updated.getAddress());
        }
        userRepo.save(user);
        return user;
    }

    @Override
    public double balanceEnquiry(String accountNo) {
        User user = userRepo.findByAccountNo(accountNo);
        if (user != null) {
            return user.getBalance();
        }
        throw new IllegalArgumentException("Account not found");
    }

}
