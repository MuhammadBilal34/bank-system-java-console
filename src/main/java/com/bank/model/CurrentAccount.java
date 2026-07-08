package com.bank.model;

// INHERITANCE - Account extend kar raha hai
// POLYMORPHISM - deposit/withdraw ka alag behavior
public class CurrentAccount extends Account {

    private double overdraftLimit; // extra feature - minus mein ja sakta hai

    public CurrentAccount(String accountId, String ownerId, double balance, double overdraftLimit) {
        super(accountId, ownerId, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Amount 0 se zyada hona chahiye!");
            return;
        }
        setBalance(getBalance() + amount);
        // Balance print nahi karo — caller ko pata nahi chalna chahiye
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Amount 0 se zyada hona chahiye!");
            return;
        }
        if (amount > getBalance() + overdraftLimit) {
            System.out.println("  [ERROR] Overdraft limit exceed! Max withdraw: Rs." + (getBalance() + overdraftLimit));
            return;
        }
        setBalance(getBalance() - amount);
        // Balance print nahi karo — caller ko pata nahi chalna chahiye
    }

    @Override
    public String getAccountType() { return "CURRENT"; }

    public double getOverdraftLimit() { return overdraftLimit; }
}