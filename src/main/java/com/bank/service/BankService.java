package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.repository.AccountRepository;
import com.bank.repository.TransactionRepository;

public class BankService {

    private AccountRepository accountRepo;
    private TransactionRepository transactionRepo;

    public BankService(AccountRepository accountRepo, TransactionRepository transactionRepo) {
        this.accountRepo     = accountRepo;
        this.transactionRepo = transactionRepo;
    }

    public void deposit(String accountId, double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Deposit amount 0 se zyada hona chahiye!");
            return;
        }
        if (amount > 10_000_000) {
            System.out.println("  [ERROR] Ek baar mein max Rs.10,000,000 deposit ho sakta hai!");
            return;
        }
        Account account = getAccountOrThrow(accountId);
        account.deposit(amount);
        // Sirf apna balance dikhao
        System.out.println("  [SUCCESS] Deposit hua: Rs." + amount + " | Aapka Balance: Rs." + account.getBalance());
        transactionRepo.save(new Transaction(
            transactionRepo.generateTransactionId(),
            accountId, Transaction.Type.DEPOSIT, amount, "Deposit"
        ));
    }

    public void withdraw(String accountId, double amount) {
        if (amount <= 0) {
            System.out.println("  [ERROR] Withdraw amount 0 se zyada hona chahiye!");
            return;
        }
        Account account = getAccountOrThrow(accountId);
        if (amount > account.getBalance()) {
            throw new InsufficientFundsException(amount, account.getBalance());
        }
        account.withdraw(amount);
        // Sirf apna balance dikhao
        System.out.println("  [SUCCESS] Withdraw hua: Rs." + amount + " | Aapka Balance: Rs." + account.getBalance());
        transactionRepo.save(new Transaction(
            transactionRepo.generateTransactionId(),
            accountId, Transaction.Type.WITHDRAW, amount, "Withdrawal"
        ));
    }

    public void transfer(String fromAccountId, String toAccountId, double amount) {
        if (fromAccountId.equals(toAccountId)) {
            System.out.println("  [ERROR] Apne hi account mein transfer nahi kar sakte!");
            return;
        }
        if (amount <= 0) {
            System.out.println("  [ERROR] Transfer amount 0 se zyada hona chahiye!");
            return;
        }
        Account from = getAccountOrThrow(fromAccountId);
        Account to   = getAccountOrThrow(toAccountId);

        if (amount > from.getBalance()) {
            throw new InsufficientFundsException(amount, from.getBalance());
        }
        from.withdraw(amount);
        to.deposit(amount);

        // Sirf sender ka apna balance dikhao — receiver ka NAHI!
        System.out.println("  [SUCCESS] Transfer complete: Rs." + amount + " bheje " + toAccountId + " ko");
        System.out.println("  Aapka remaining balance: Rs." + from.getBalance());

        transactionRepo.save(new Transaction(
            transactionRepo.generateTransactionId(),
            fromAccountId, Transaction.Type.TRANSFER, amount, "Transfer to " + toAccountId
        ));
        transactionRepo.save(new Transaction(
            transactionRepo.generateTransactionId(),
            toAccountId, Transaction.Type.TRANSFER, amount, "Transfer from " + fromAccountId
        ));
    }

    public double getBalance(String accountId) {
        return getAccountOrThrow(accountId).getBalance();
    }

    public void printTransactionHistory(String accountId) {
        getAccountOrThrow(accountId);
        var history = transactionRepo.findByAccountId(accountId);
        if (history.isEmpty()) {
            System.out.println("  Koi transaction nahi mili.");
            return;
        }
        System.out.println("\n  --- Transaction History: " + accountId + " ---");
        for (Transaction t : history) System.out.println("  " + t);
    }

    private Account getAccountOrThrow(String accountId) {
        Account account = accountRepo.findById(accountId);
        if (account == null) throw new AccountNotFoundException(accountId);
        return account;
    }
}