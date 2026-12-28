package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class LoopAnswer {

    /** Question 1 */
    public void PositiveNegativeStatement() {
        System.out.println("========== Q1 ==========");

        Scanner sc = new Scanner(System.in);

        System.out.print("정수를 하나 입력하세요 : ");
        int input = sc.nextInt();

        if (input > 0) {
            System.out.println("양수다");
        } else {
            System.out.println("음수다");
        }
    }

    /** Question 2 */
    public void EvenOddStatement() {
        System.out.println("========== Q2 ==========");

        Scanner sc = new Scanner(System.in);

        System.out.print("정수를 하나 입력하세요 : ");
        int input = sc.nextInt();

        if (input % 2 == 0) {
            System.out.println("짝수다");
        } else {
            System.out.println("홀수다");
        }
    }

    /** Question 3 */
    public void SumStatement() {
        System.out.println("========== Q3 ==========");

        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }

        System.out.println("1부터 10까지의 합 : " + sum);
    }

    /** Question 4 */
    public void ScannerSumStatement() {
        System.out.println("========== Q4 ==========");

        Scanner sc = new Scanner(System.in);
        int input = 0;
        int sum = 0;

        System.out.print("정수를 입력하세요 : ");
        input = sc.nextInt();

        for (int i = 1; i <= input; i++) {
            sum += i;
        }

        System.out.printf("1부터 %d까지의 합 : %d\n", input, sum);
    }

    /** Question 5 */
    public void ScannerEvenSumStatement() {
        System.out.println("========== Q5 ==========");

        Scanner sc = new Scanner(System.in);
        int input = 0;
        int sum = 0;

        System.out.print("정수를 입력하세요 : ");
        input = sc.nextInt();

        for (int i = 1; i <= input; i++) {
            if (i % 2 == 0) {
                sum += i;
            }
        }

        System.out.printf("1부터 %d까지 짝수의 합 : %d\n", input, sum);
    }

}
