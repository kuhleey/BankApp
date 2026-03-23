/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankapp;

/**
 *
 * @author Student
 */
import java.util.ArrayList;
import java.util.Scanner;

public class BankApp {

    static ArrayList<Account> accounts = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========================");
            System.out.println("   BANKING SYSTEM");
            System.out.println("========================");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Accounts");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            choice = Integer.parseInt(input.nextLine());

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> printReport();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option");
            }

        } while (choice != 5);
    }

    public static void createAccount() {

        System.out.print("Account Number: ");
        String accNum = input.nextLine();

        System.out.print("Owner Name: ");
        String name = input.nextLine();

        Account acc = new Account(accNum, name, 0);
        accounts.add(acc);

        System.out.println("Account created successfully!");
    }

    public static void depositMoney() {

        Account acc = findAccount();

        if (acc != null) {
            System.out.print("Enter deposit amount: ");
            double amount = Double.parseDouble(input.nextLine());

            acc.deposit(amount);
            System.out.println("Deposit successful!");
        }
    }

    public static void withdrawMoney() {

        Account acc = findAccount();

        if (acc != null) {
            System.out.print("Enter withdraw amount: ");
            double amount = Double.parseDouble(input.nextLine());

            if (acc.withdraw(amount)) {
                System.out.println("Withdrawal successful!");
            } else {
                System.out.println("Insufficient balance!");
            }
        }
    }

    public static Account findAccount() {

        System.out.print("Enter account number: ");
        String accNum = input.nextLine();

        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accNum)) {
                return a;
            }
        }

        System.out.println("Account not found!");
        return null;
    }

    public static void printReport() {

        System.out.println("\n=== BANK REPORT ===");

        for (Account a : accounts) {
            System.out.println("Account: " + a.getAccountNumber());
            System.out.println("Owner: " + a.getOwnerName());
            System.out.println("Balance: R" + a.getBalance());
            System.out.println("--------------------");
        }

        System.out.println("Total Accounts: " + accounts.size());
    }
}
