package com.bank.repository;

import com.bank.model.Account;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// REPOSITORY PATTERN - data store/retrieve karna ek jagah
// Abhi HashMap use kar rahe (baad mein MySQL se replace hoga)
public class AccountRepository {

    // HashMap = in-memory database (key: accountId, value: Account object)
    private Map<String, Account> accounts = new HashMap<>();
    private int counter = 1000; // account ID counter

    // Naya account save karo
    public void save(Account account) {
        accounts.put(account.getAccountId(), account);
    }

    // ID se account dhundo
    public Account findById(String accountId) {
        return accounts.get(accountId); // null return hoga agar nahi mila
    }

    // Saare accounts
    public List<Account> findAll() {
        return new ArrayList<>(accounts.values());
    }

    // Customer ke saare accounts
    public List<Account> findByOwnerId(String ownerId) {
        List<Account> result = new ArrayList<>();
        for (Account acc : accounts.values()) {
            if (acc.getOwnerId().equals(ownerId)) {
                result.add(acc);
            }
        }
        return result;
    }

    // Unique account ID generate karo
    public String generateAccountId() {
        return "ACC" + (counter++);
    }

    public boolean exists(String accountId) {
        return accounts.containsKey(accountId);
    }
}
