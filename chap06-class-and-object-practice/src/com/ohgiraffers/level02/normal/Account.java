package com.ohgiraffers.level02.normal;

public class Account {

    private String accountNumber;
    private int balance = 0;

    public void deposit(int amount) {
        balance += amount;
    }

    public String getAccountNumber() {
        return accountNumber = "123-456";
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
