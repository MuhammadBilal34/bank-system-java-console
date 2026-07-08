package com.bank.repository;

import com.bank.model.Transaction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionRepository {

    private Map<String, Transaction> transactions = new HashMap<>();
    private int counter = 1;

    public void save(Transaction transaction) {
        transactions.put(transaction.getTransactionId(), transaction);
    }

    public List<Transaction> findByAccountId(String accountId) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction t : transactions.values()) {
            if (t.getAccountId().equals(accountId)) result.add(t);
        }
        return result;
    }

    public String generateTransactionId() {
        return "TXN" + String.format("%04d", counter++);
    }
}
