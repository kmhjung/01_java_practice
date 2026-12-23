package com.ohgiraffers.level01.basic;

public class Calculator {

    public void checkMethod() {
        System.out.println("메소드 호출 확인");
    }

    public int sumTwoNumber(int a, int b) {
        int result = a + b;
        System.out.printf("%d과 %d의 합 : %d\n", a, b, result);
        return result;
    }

    public int minusTwoNumber(int a, int b) {
        int result = a - b;
        System.out.printf("%d과 %d의 차 : %d\n", a, b, result);
        return result;
    }

    public int multiTwoNumber(int a, int b) {
        int result = a * b;
        System.out.printf("%d과 %d의 곱 : %d\n", a, b, result);
        return result;
    }

    public int divideTwoNumber(int a, int b) {
        int result = a / b;
        System.out.printf("%d과 %d의 나눈 후 몫 : %d\n", a, b, result);
        return result;
    }

}
