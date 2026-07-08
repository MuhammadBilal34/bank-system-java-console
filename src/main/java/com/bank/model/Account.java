package com.bank.model;

// ABSTRACT CLASS - Direct object nahi ban sakta
// OOP Concept: Abstraction + Encapsulation
public abstract class Account {

    // ENCAPSULATION - private fields, bahar se direct access nahi
    private String accountId;
    private String ownerId;
    private double balance;

    // CONSTRUCTOR - object banate waqt values set karo
    public Account(String accountId, String ownerId, double balance) {
        this.accountId = accountId;
        this.ownerId = ownerId;
        this.balance = balance;
    }

    // ABSTRACTION - sirf signature, implementation child mein hogi
    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);
    public abstract String getAccountType();

    // GETTERS - controlled access to private fields
    public String getAccountId() { return accountId; }
    public String getOwnerId()   { return ownerId; }
    public double getBalance()   { return balance; }

    // PROTECTED - sirf child class use kar sakti hai
    protected void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "[" + getAccountType() + "] ID: " + accountId + " | Balance: Rs." + balance;
    }
}
