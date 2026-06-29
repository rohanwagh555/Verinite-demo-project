package com.verinite;
import java.util.concurrent.Callable;
public class TransactionTask implements Callable<String> {

    private Account account;
    private TransactionType type;
    private double amount;

    public TransactionTask(Account account,  TransactionType type, double amount) {
        this.account = account;
        this.type = type;
        this.amount = amount;
    }

    @Override
    public String call() {

        try {

            switch (type) {

                case DEPOSIT:
                    account.deposit(amount);
                    break;

                case WITHDRAW:
                    account.withdraw(amount);
                    break;
            }

            return Thread.currentThread().getName()
                    + " Transaction Successful";

        } catch (Exception e) {
            return e.getMessage();
        }
    }}
