package com.bank.service;

import com.bank.model.Customer;
import com.bank.repository.CustomerRepository;

public class CustomerService {

    private CustomerRepository customerRepo;

    public CustomerService(CustomerRepository customerRepo) {
        this.customerRepo = customerRepo;
    }

    public Customer register(String name, String email, String password) {
        // BUG 1 FIX: Empty fields check
        if (name == null || name.trim().isEmpty()) {
            System.out.println("  [ERROR] Name khali nahi ho sakta!");
            return null;
        }
        // BUG 2 FIX: Email format check
        if (email == null || !email.contains("@") || !email.contains(".")) {
            System.out.println("  [ERROR] Valid email daalo! (e.g. name@gmail.com)");
            return null;
        }
        // BUG 3 FIX: Password length check
        if (password == null || password.length() < 4) {
            System.out.println("  [ERROR] Password kam se kam 4 characters ka hona chahiye!");
            return null;
        }
        if (customerRepo.emailExists(email.toLowerCase().trim())) {
            System.out.println("  [ERROR] Yeh email pehle se registered hai!");
            return null;
        }
        String id = customerRepo.generateCustomerId();
        // BUG 4 FIX: email lowercase save karo taake login case-sensitive na ho
        Customer customer = new Customer(id, name.trim(), email.toLowerCase().trim(), password);
        customerRepo.save(customer);
        System.out.println("  [SUCCESS] Customer registered! ID: " + id);
        return customer;
    }

    public Customer login(String email, String password) {
        // BUG 5 FIX: empty check login mein bhi
        if (email == null || email.trim().isEmpty()) {
            System.out.println("  [ERROR] Email daalo!");
            return null;
        }
        if (password == null || password.trim().isEmpty()) {
            System.out.println("  [ERROR] Password daalo!");
            return null;
        }
        // BUG 4 FIX: lowercase se dhundo
        Customer customer = customerRepo.findByEmail(email.toLowerCase().trim());
        if (customer == null) {
            System.out.println("  [ERROR] Email registered nahi hai!");
            return null;
        }
        if (!customer.checkPassword(password)) {
            System.out.println("  [ERROR] Wrong password!");
            return null;
        }
        System.out.println("  [SUCCESS] Login successful! Welcome, " + customer.getName());
        return customer;
    }

    public Customer getCustomer(String customerId) {
        return customerRepo.findById(customerId);
    }

    public void printAllCustomers() {
        var all = customerRepo.findAll();
        if (all.isEmpty()) { System.out.println("  Koi customer nahi."); return; }
        for (Customer c : all) System.out.println("  " + c);
    }
}
