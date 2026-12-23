package com.ohgiraffers.level01.basic;

public class Application01 {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        calculator.checkMethod();
        calculator.sumTwoNumber(10, 20);
        calculator.minusTwoNumber(10, 5);
        calculator.multiTwoNumber(10, 5);
        calculator.divideTwoNumber(10, 5);

    }

}
