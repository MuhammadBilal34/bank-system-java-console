package com.bank.ui;

import com.bank.model.Account;
import com.bank.model.Customer;
import com.bank.service.AccountService;
import com.bank.service.BankService;
import com.bank.service.CustomerService;
import java.util.List;
import java.util.Scanner;

public class MainMenu {

    private Scanner scanner;
    private CustomerService customerService;
    private AccountService  accountService;
    private BankService     bankService;
    private Customer        loggedInCustomer;

    public MainMenu(CustomerService cs, AccountService as, BankService bs) {
        this.scanner         = new Scanner(System.in);
        this.customerService = cs;
        this.accountService  = as;
        this.bankService     = bs;
    }

    public void start() {
        System.out.println("==========================================");
        System.out.println("   WELCOME TO BILAL BANK SYSTEM");
        System.out.println("==========================================");
        while (true) {
            if (loggedInCustomer == null) showGuestMenu();
            else showCustomerMenu();
        }
    }

    private void showGuestMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> doRegister();
            case "2" -> doLogin();
            case "3" -> { System.out.println("Goodbye!"); System.exit(0); }
            default  -> System.out.println("  [ERROR] Sirf 1, 2, ya 3 daalo!");
        }
    }

    private void showCustomerMenu() {
        System.out.println("\n--- WELCOME " + loggedInCustomer.getName().toUpperCase() + " ---");
        System.out.println("1. Open New Account");
        System.out.println("2. View My Accounts");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. Transaction History");
        System.out.println("7. Logout");
        System.out.print("Choose: ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> doOpenAccount();
            case "2" -> doViewAccounts();
            case "3" -> doDeposit();
            case "4" -> doWithdraw();
            case "5" -> doTransfer();
            case "6" -> doTransactionHistory();
            case "7" -> { loggedInCustomer = null; System.out.println("  Logged out!"); }
            default  -> System.out.println("  [ERROR] Sirf 1-7 mein se choose karo!");
        }
    }

    private void doRegister() {
        System.out.println("\n-- REGISTER --");
        System.out.print("Name: ");     String name  = scanner.nextLine();
        System.out.print("Email: ");    String email = scanner.nextLine();
        System.out.print("Password: "); String pass  = scanner.nextLine();
        customerService.register(name, email, pass);
    }

    private void doLogin() {
        System.out.println("\n-- LOGIN --");
        System.out.print("Email: ");    String email = scanner.nextLine();
        System.out.print("Password: "); String pass  = scanner.nextLine();
        loggedInCustomer = customerService.login(email, pass);
    }

    private void doOpenAccount() {
        System.out.println("\n-- OPEN ACCOUNT --");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.print("Choose: ");
        String type = scanner.nextLine().trim();

        // FIXED: Pehle check karo account already hai ya nahi — amount poochne se PEHLE
        if (type.equals("1")) {
            List<Account> existing = accountService.getCustomerAccounts(loggedInCustomer.getCustomerId());
            for (Account a : existing) {
                if (a.getAccountType().equals("SAVINGS")) {
                    System.out.println("  [ERROR] Aapka pehle se ek Savings Account exist karta hai!");
                    return;
                }
            }
            double balance = readAmount("Initial Deposit (Rs.): ");
            if (balance < 0) return;
            if (balance < 100) { System.out.println("  [ERROR] Minimum Rs.100 deposit karo!"); return; }
            double rate = readAmount("Interest Rate (%): ");
            if (rate < 0) return;
            accountService.createSavingsAccount(loggedInCustomer.getCustomerId(), balance, rate);

        } else if (type.equals("2")) {
            List<Account> existing = accountService.getCustomerAccounts(loggedInCustomer.getCustomerId());
            for (Account a : existing) {
                if (a.getAccountType().equals("CURRENT")) {
                    System.out.println("  [ERROR] Aapka pehle se ek Current Account exist karta hai!");
                    return;  // AMOUNT POOCHNE SE PEHLE RETURN — user ko frustration nahi hoga
                }
            }
            double balance = readAmount("Initial Deposit (Rs.): ");
            if (balance < 0) return;
            if (balance < 100) { System.out.println("  [ERROR] Minimum Rs.100 deposit karo!"); return; }
            double limit = readAmount("Overdraft Limit (Rs.): ");
            if (limit < 0) return;
            accountService.createCurrentAccount(loggedInCustomer.getCustomerId(), balance, limit);

        } else {
            System.out.println("  [ERROR] Sirf 1 ya 2 choose karo!");
        }
    }

    private void doViewAccounts() {
        System.out.println("\n-- MY ACCOUNTS --");
        List<Account> accounts = accountService.getCustomerAccounts(loggedInCustomer.getCustomerId());
        if (accounts.isEmpty()) {
            System.out.println("  Koi account nahi. Option 1 se pehle account open karo!");
            return;
        }
        for (Account a : accounts) System.out.println("  " + a);
    }

    private void doDeposit() {
        List<Account> accounts = accountService.getCustomerAccounts(loggedInCustomer.getCustomerId());
        if (accounts.isEmpty()) { System.out.println("  Pehle account open karo!"); return; }
        System.out.println("\n  Aapke accounts:");
        for (Account a : accounts) System.out.println("  " + a);
        System.out.print("\nAccount ID: "); String id = scanner.nextLine().trim();
        if (!isOwner(id, accounts)) { System.out.println("  [ERROR] Yeh account aapka nahi hai!"); return; }
        double amt = readAmount("Amount (Rs.): ");
        if (amt < 0) return;
        try { bankService.deposit(id, amt); }
        catch (Exception e) { System.out.println("  [ERROR] " + e.getMessage()); }
    }

    private void doWithdraw() {
        List<Account> accounts = accountService.getCustomerAccounts(loggedInCustomer.getCustomerId());
        if (accounts.isEmpty()) { System.out.println("  Pehle account open karo!"); return; }
        System.out.println("\n  Aapke accounts:");
        for (Account a : accounts) System.out.println("  " + a);
        System.out.print("\nAccount ID: "); String id = scanner.nextLine().trim();
        if (!isOwner(id, accounts)) { System.out.println("  [ERROR] Yeh account aapka nahi hai!"); return; }
        double amt = readAmount("Amount (Rs.): ");
        if (amt < 0) return;
        try { bankService.withdraw(id, amt); }
        catch (Exception e) { System.out.println("  [ERROR] " + e.getMessage()); }
    }

    private void doTransfer() {
        List<Account> accounts = accountService.getCustomerAccounts(loggedInCustomer.getCustomerId());
        if (accounts.isEmpty()) { System.out.println("  Pehle account open karo!"); return; }
        System.out.println("\n  Aapke accounts:");
        for (Account a : accounts) System.out.println("  " + a);
        System.out.print("\nFrom Account ID: "); String from = scanner.nextLine().trim();
        if (!isOwner(from, accounts)) { System.out.println("  [ERROR] Yeh account aapka nahi hai!"); return; }
        System.out.print("To Account ID: "); String to = scanner.nextLine().trim();
        double amt = readAmount("Amount (Rs.): ");
        if (amt < 0) return;
        try { bankService.transfer(from, to, amt); }
        catch (Exception e) { System.out.println("  [ERROR] " + e.getMessage()); }
    }

    private void doTransactionHistory() {
        List<Account> accounts = accountService.getCustomerAccounts(loggedInCustomer.getCustomerId());
        if (accounts.isEmpty()) { System.out.println("  Pehle account open karo!"); return; }
        System.out.println("\n  Aapke accounts:");
        for (Account a : accounts) System.out.println("  " + a);
        System.out.print("\nAccount ID: "); String id = scanner.nextLine().trim();
        if (!isOwner(id, accounts)) { System.out.println("  [ERROR] Yeh account aapka nahi hai!"); return; }
        try { bankService.printTransactionHistory(id); }
        catch (Exception e) { System.out.println("  [ERROR] " + e.getMessage()); }
    }

    private double readAmount(String prompt) {
        System.out.print(prompt);
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  [ERROR] Sirf numbers daalo! (e.g. 5000)");
            return -1;
        }
    }

    private boolean isOwner(String accountId, List<Account> accounts) {
        for (Account a : accounts) {
            if (a.getAccountId().equals(accountId)) return true;
        }
        return false;
    }
}