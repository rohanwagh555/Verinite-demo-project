package com.verinite;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ATMApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        while (true) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Search Account");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Account Number: ");
                        int accNo = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        bank.createAccount(accNo, name, balance);

                        break;

                    case 2:

                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double depositAmt = sc.nextDouble();

                        Account depAcc = bank.searchAccount(accNo);

                        Future<String> depositResult =
                                executor.submit(
                                        new TransactionTask(
                                                depAcc,
                                                TransactionType.DEPOSIT,
                                                depositAmt));

                        System.out.println(depositResult.get());

                        break;

                    case 3:

                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double withdrawAmt = sc.nextDouble();

                        Account withAcc = bank.searchAccount(accNo);

                        Future<String> withdrawResult =
                                executor.submit(
                                        new TransactionTask(
                                                withAcc,
                                                TransactionType.WITHDRAW,
                                                withdrawAmt));

                        System.out.println(withdrawResult.get());

                        break;

                    case 4:

                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();

                        System.out.println(bank.searchAccount(accNo));

                        break;

                    case 5:

                        System.out.print("Enter Account Number: ");
                        accNo = sc.nextInt();

                        Account balAcc = bank.searchAccount(accNo);

                        System.out.println(
                                "Available Balance: "
                                        + balAcc.getBalance());

                        break;

                    case 6:

                        executor.shutdown();
                        System.out.println("Thank You!");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
