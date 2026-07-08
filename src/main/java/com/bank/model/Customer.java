package com.bank.model;

import java.util.ArrayList;
import java.util.List;

// OOP Concept: Encapsulation + Composition
// Composition - Customer ke ANDAR accounts ki list hai
public class Customer {

    private String customerId;
    private String name;
    private String email;
    private String password;
    private List<Account> accounts; // COMPOSITION - Customer has Accounts

    public Customer(String customerId, String name, String email, String password) {
        this.customerId = customerId;
        this.name       = name;
        this.email      = email;
        this.password   = password;
        this.accounts   = new ArrayList<>(); // empty list start mein
    }

    // Account add karna
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("  Account added for: " + name);
    }

    // Password check karna (login ke liye)
    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    // Getters
    public String getCustomerId() { return customerId; }
    public String getName()       { return name; }
    public String getEmail()      { return email; }
    public List<Account> getAccounts() { return accounts; }

    @Override
    public String toString() {
        return "Customer[" + customerId + "] " + name + " | " + email + " | Accounts: " + accounts.size();
    }
}
