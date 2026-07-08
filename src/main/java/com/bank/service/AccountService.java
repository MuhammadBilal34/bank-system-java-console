package com.bank.service;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.SavingsAccount;
import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import java.util.List;

public class AccountService {

    private AccountRepository accountRepo;
    private CustomerRepository customerRepo;

    public AccountService(AccountRepository accountRepo, CustomerRepository customerRepo) {
        this.accountRepo  = accountRepo;
        this.customerRepo = customerRepo;
    }

    // Helper - check karo customer ke paas already yeh type hai ya nahi
    private boolean hasAccountOfType(String customerId, String type) {
        List<Account> existing = accountRepo.findByOwnerId(customerId);
        for (Account acc : existing) {
            if (acc.getAccountType().equals(type)) return true;
        }
        return false;
    }

    // Savings account banao
    public SavingsAccount createSavingsAccount(String customerId, double initialBalance, double interestRate) {
        // CHECK - already savings account hai?
        if (hasAccountOfType(customerId, "SAVINGS")) {
            System.out.println("  [ERROR] Aapka pehle se ek Savings Account exist karta hai!");
            return null;
        }
        String id = accountRepo.generateAccountId();
        SavingsAccount account = new SavingsAccount(id, customerId, initialBalance, interestRate);
        accountRepo.save(account);
        var customer = customerRepo.findById(customerId);
        if (customer != null) customer.addAccount(account);
        System.out.println("  [SUCCESS] Savings Account created: " + id);
        return account;
    }

    // Current account banao
    public CurrentAccount createCurrentAccount(String customerId, double initialBalance, double overdraftLimit) {
        // CHECK - already current account hai?
        if (hasAccountOfType(customerId, "CURRENT")) {
            System.out.println("  [ERROR] Aapka pehle se ek Current Account exist karta hai!");
            return null;
        }
        String id = accountRepo.generateAccountId();
        CurrentAccount account = new CurrentAccount(id, customerId, initialBalance, overdraftLimit);
        accountRepo.save(account);
        var customer = customerRepo.findById(customerId);
        if (customer != null) customer.addAccount(account);
        System.out.println("  [SUCCESS] Current Account created: " + id);
        return account;
    }

    public Account getAccount(String accountId) {
        return accountRepo.findById(accountId);
    }

    public List<Account> getCustomerAccounts(String customerId) {
        return accountRepo.findByOwnerId(customerId);
    }

    public void printAccount(String accountId) {
        Account acc = accountRepo.findById(accountId);
        if (acc == null) { System.out.println("  Account not found!"); return; }
        System.out.println("  " + acc);
    }
}
