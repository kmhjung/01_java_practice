package com.ohgiraffers.level02.normal;

public class AccountRun {

    public static void main(String[] args) {

        Account account = new Account();

        System.out.println("계좌번호 : " + account.getAccountNumber());
        account.deposit(5000);
        System.out.println("잔액 : " + account.getBalance());

    }

}
