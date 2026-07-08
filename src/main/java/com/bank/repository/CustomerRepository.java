package com.bank.repository;

import com.bank.model.Customer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomerRepository {

    private Map<String, Customer> customers = new HashMap<>();
    private int counter = 100;

    public void save(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    public Customer findById(String customerId) {
        return customers.get(customerId);
    }

    public Customer findByEmail(String email) {
        for (Customer c : customers.values()) {
            if (c.getEmail().equals(email)) return c;
        }
        return null;
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    public String generateCustomerId() {
        return "CUST" + (counter++);
    }

    public boolean emailExists(String email) {
        return findByEmail(email) != null;
    }
}
