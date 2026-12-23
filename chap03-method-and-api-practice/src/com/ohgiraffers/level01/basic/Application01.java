package com.ohgiraffers.level01.basic;

public class Application01 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        calculator.checkMethod();
        System.out.println("10과 20의 합 : " + calculator.sumTwoNumber(10, 20));
        System.out.println("10과 5의 차 : " + calculator.minusTwoNumber(10, 5));
        System.out.println("10과 5의 곱 : " + calculator.multiTwoNumber(10, 5));
        System.out.println("10과 5의 나눈 후 몫 : " + calculator.divideTwoNumber(10, 5));

    }

}
