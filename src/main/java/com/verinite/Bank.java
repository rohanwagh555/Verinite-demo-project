package com.verinite;
import java.util.HashMap;
import java.util.Map;

public class Bank {

    private Map<Integer, Account> accounts = new HashMap<>();

    public void createAccount(int accNo, String name, double balance) {

        Account account = new Account(accNo, name, balance);
        accounts.put(accNo, account);

        System.out.println("Account Created Successfully");
    }

    public Account searchAccount(int accNo) throws ATMException {

        Account account = accounts.get(accNo);

        if (account == null) {
            throw new ATMException("Account Not Found!");
        }

        return account;
    }
}