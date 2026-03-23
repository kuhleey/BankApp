/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bankapp;

/**
 *
 * @author Student
 */


public class BankTest {

    public static void main(String[] args) {
        testDeposit();
        testWithdraw();
        testWithdrawFail();
    }

    public static void testDeposit() {
        Account acc = new Account("1", "Test", 100);
        acc.deposit(50);
        System.out.println(acc.getBalance() == 150 ? "testDeposit: PASS" : "testDeposit: FAIL");
    }

    public static void testWithdraw() {
        Account acc = new Account("2", "Test", 100);
        boolean result = acc.withdraw(50);
        System.out.println(result && acc.getBalance() == 50 ? "testWithdraw: PASS" : "testWithdraw: FAIL");
    }

    public static void testWithdrawFail() {
        Account acc = new Account("3", "Test", 100);
        boolean result = acc.withdraw(200);
        System.out.println(!result ? "testWithdrawFail: PASS" : "testWithdrawFail: FAIL");
    }
}
