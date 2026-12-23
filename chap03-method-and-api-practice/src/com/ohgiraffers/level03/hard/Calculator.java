package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class Calculator {

    public void scannerCalculator() {

        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 정수 : ");
        int input1 = sc.nextInt();

        System.out.print("두 번째 정수 :");
        int input2 = sc.nextInt();

        System.out.print("연산 기호 (+, -, *, /) : ");
        char op = sc.next().charAt(0);

        int result = 0;

        switch (op) {
            case '+' : result = input1 + input2; break;
            case '-' : result = input1 - input2; break;
            case '*' : result = input1 * input2; break;
            case '/' :
                if (input2 == 0) {
                    System.out.println("0으로 나눌 수 없습니다.");
                    return;
                } else {
                    result = input1 / input2; break;
                }
            default:
                System.out.println("지원하지 않는 연산입니다.");
                return;
        }

        System.out.printf("%d %c %d = %d", input1, op, input2, result);

    };

}
