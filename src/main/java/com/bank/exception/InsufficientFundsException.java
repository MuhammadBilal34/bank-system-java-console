package com.bank.exception;

// OOP Concept: Inheritance - RuntimeException extend kar raha hai
// Custom Exception - apni marzi ka error message
public class InsufficientFundsException extends RuntimeException {

    private double amount;
    private double balance;

    public InsufficientFundsException(double amount, double balance) {
        super("Insufficient funds! Withdraw attempt: Rs." + amount + " | Available: Rs." + balance);
        this.amount  = amount;
        this.balance = balance;
    }

    public double getAmount()  { return amount; }
    public double getBalance() { return balance; }
}
