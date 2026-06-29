package com.verinite;

public class Account {

    private int accountNumber;
    private String accountHolderName;
    private double balance;

    public Account(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public synchronized void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " deposited successfully.");
    }

    public synchronized void withdraw(double amount) throws ATMException {

        if (amount > balance) {
            throw new ATMException("Insufficient Balance!");
        }

        balance -= amount;
        System.out.println(amount + " withdrawn successfully.");
    }

    public synchronized double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return "Account No: " + accountNumber +
                ", Name: " + accountHolderName +
                ", Balance: " + balance;
    }
}
