package com.bank;

import com.bank.repository.AccountRepository;
import com.bank.repository.CustomerRepository;
import com.bank.repository.TransactionRepository;
import com.bank.service.AccountService;
import com.bank.service.BankService;
import com.bank.service.CustomerService;
import com.bank.ui.MainMenu;

// ENTRY POINT - Yahan se sab start hota hai
// OOP Concept: Dependency Injection - sab objects yahan banao aur inject karo
public class Main {

    public static void main(String[] args) {

        // 1. Repositories banao (data store)
        AccountRepository     accountRepo     = new AccountRepository();
        CustomerRepository    customerRepo    = new CustomerRepository();
        TransactionRepository transactionRepo = new TransactionRepository();

        // 2. Services banao (business logic) - repositories inject karo
        CustomerService customerService = new CustomerService(customerRepo);
        AccountService  accountService  = new AccountService(accountRepo, customerRepo);
        BankService     bankService     = new BankService(accountRepo, transactionRepo);

        // 3. UI banao - services inject karo
        MainMenu menu = new MainMenu(customerService, accountService, bankService);

        // 4. Start karo!
        menu.start();
    }
}
