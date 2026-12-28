package com.ohgiraffers.level02.normal;

import java.util.Scanner;

public class LoopAnswer {

    /** Q1 */
    public void EvenOddStatement() {
        System.out.println("========== Q1 ==========");

        Scanner sc = new Scanner(System.in);
        int input = 0;

        System.out.print("정수를 입력하세요 : ");
        input = sc.nextInt();

        if (input >= 1 && input <= 10) {
            if (input % 2 == 0) {
                System.out.println("짝수다");
            } else {
                System.out.println("홀수다");
            }
        } else {
            System.out.println("반드시 1 ~ 10 사이의 정수를 입력해야 합니다.");
        }
    }

    /** Q2 */
    public void BmiStatement() {
        System.out.println("========== Q2 ==========");

        Scanner sc = new Scanner(System.in);
        double weight = 0.0;
        double height = 0.0;
        int bmi = (int) (weight / (height * height));

        System.out.print("체중(kg)을 입력하세요 : ");
        weight = sc.nextDouble();
        System.out.print("신장(m)을 입력하세요 : ");
        height = sc.nextDouble();

        if (bmi < 20) {
            System.out.println("당신은 저체중입니다.");
        } else if (bmi >= 20 && bmi < 25) {
            System.out.println("당신은 정상체중입니다.");
        } else if (bmi >= 25 && bmi < 30) {
            System.out.println("당신은 과체중입니다.");
        } else {
            System.out.println("당신은 비만입니다.");
        }

    }

    /** Q3 */
    public void printCharacters() {
        System.out.println("========== Q4 ==========");

        Scanner sc = new Scanner(System.in);

        System.out.print("문자열을 입력하세요 : ");
        String input = sc.nextLine();

        for (int i = 0; i < input.length(); i++) {
            System.out.printf("%d : %c",i,input.charAt(i));
        }
    }

}
