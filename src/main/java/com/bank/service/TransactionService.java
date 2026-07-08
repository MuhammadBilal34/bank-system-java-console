package com.bank.service;

import com.bank.model.Transaction;
import com.bank.repository.TransactionRepository;
import java.util.List;

public class TransactionService {
    private TransactionRepository transactionRepo;

    public TransactionService(TransactionRepository transactionRepo) { this.transactionRepo = transactionRepo; }

    public void printHistory(String accountId) {
        List<Transaction> history = transactionRepo.findByAccountId(accountId);
        if (history.isEmpty()) { System.out.println("  No transactions found."); return; }
        System.out.println("  --- Transaction History [" + accountId + "] ---");
        for (Transaction t : history) System.out.println("  " + t);
    }
}
