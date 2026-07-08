package com.bank.model;

// INHERITANCE - Account se sab kuch le raha hai
// OOP Concept: Inheritance + Polymorphism
public class SavingsAccount extends Account {

    private double interestRate; // extra field sirf SavingsAccount mein

    // CONSTRUCTOR - super() se parent ka constructor call kiya
    public SavingsAccount(String accountId, String ownerId, double balance, double interestRate) {
        super(accountId, ownerId, balance);
        this.interestRate = interestRate;
    }

    // POLYMORPHISM - @Override matlab apna alag implementation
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
        if (amount > getBalance()) {
            System.out.println("  [ERROR] Insufficient funds! Balance: Rs." + getBalance());
            return;
        }
        setBalance(getBalance() - amount);
        // Balance print nahi karo — caller ko pata nahi chalna chahiye
    }

    @Override
    public String getAccountType() { return "SAVINGS"; }

    // SavingsAccount ka apna special method
    public void applyInterest() {
        double interest = getBalance() * interestRate / 100;
        setBalance(getBalance() + interest);
        System.out.println("  [INTEREST] Applied: Rs." + interest + " | New Balance: Rs." + getBalance());
    }

    public double getInterestRate() { return interestRate; }
}