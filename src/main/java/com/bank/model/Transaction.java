package com.bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// OOP Concept: Encapsulation - ek transaction ki poori info ek jagah
public class Transaction {

    // ENUM - sirf yeh 3 types allowed hain
    public enum Type { DEPOSIT, WITHDRAW, TRANSFER }

    private String transactionId;
    private String accountId;
    private Type   type;
    private double amount;
    private String description;
    private String dateTime;

    public Transaction(String transactionId, String accountId, Type type, double amount, String description) {
        this.transactionId = transactionId;
        this.accountId     = accountId;
        this.type          = type;
        this.amount        = amount;
        this.description   = description;
        this.dateTime      = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }

    // Getters
    public String getTransactionId() { return transactionId; }
    public String getAccountId()     { return accountId; }
    public Type   getType()          { return type; }
    public double getAmount()        { return amount; }
    public String getDescription()   { return description; }
    public String getDateTime()      { return dateTime; }

    @Override
    public String toString() {
        return "[" + dateTime + "] " + type + " | Rs." + amount + " | " + description;
    }
}
