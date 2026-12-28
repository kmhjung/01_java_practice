package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class HardQuestionSolution {

    /** Q1. 두개의 정수, 연산기호를 입력받아 계산기 만들기 */
    public void calculator() {
        System.out.println("========== Q1 ==========");
        int input1, input2;             // 입력 받을 정수
        char op;                        // 입력 받을 연산기호

        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 정수 : ");
        input1 = sc.nextInt();
        System.out.print("두 번째 정수 : ");
        input2 = sc.nextInt();
        sc.nextLine();
        System.out.print("연산 기호를 입력하세요 : ");
        op = sc.nextLine().charAt(0);

        switch (op) {
            case '+' :
                System.out.printf("%d + %d = %d\n", input1, input2, (input1 + input2));
                break;
            case '-' :
                System.out.printf("%d - %d = %d\n", input1, input2, (input1 - input2));
                break;
            case '*' :
                System.out.printf("%d * %d = %d\n", input1, input2, (input1 * input2));
                break;
            case '/' :
                System.out.printf("%d / %d = %d\n", input1, input2, (input1 / input2));
                break;
            case '%' :
                System.out.printf("%d %% %d = %d\n", input1, input2, (input1 % input2));
                break;
            default:
                System.out.println("입력하신 연산은 없습니다. 프로그램을 종료합니다.");
        }

        System.out.println();
    }

    /** Q2. 과일 이름을 입력받아 상품명, 가격 출력하기 */
    public void printFruitInfo() {
        System.out.println("========== Q2 ==========");
        String fruit;                   // 입력 받을 과일 이름

        Scanner sc = new Scanner(System.in);
        System.out.print("과일 이름을 입력하세요 : ");
        fruit = sc.nextLine();

        switch (fruit) {
            case "사과" :
                System.out.println("사과의 가격은 1000원 입니다.");
                break;
            case "바나나" :
                System.out.println("바나나의 가격은 2000원 입니다.");
                break;
            case "복숭아" :
                System.out.println("복숭아의 가격은 3000원 입니다.");
                break;
            case "키위" :
                System.out.println("키위의 가격은 4000원 입니다.");
                break;
            default:
                System.out.println("준비된 상품이 없습니다.");
        }

        System.out.println();
    }

    /** Q3. 숫자야구게임 */
    public void randomQuiz() {
        System.out.println("========== Q3 ==========");
        int input = 0;              // 입력 받을 정수
        int ans = 0;                // 생성되 난수
        int count = 0;              // 반복문 반복 횟수

        Scanner sc = new Scanner(System.in);
        ans = (int) (Math.random() * 99 + 1);

        do {
            System.out.print("정수를 입력하세요 : ");
            input = sc.nextInt();
            count++;
            if (input < ans) {
                System.out.println("입력하신 정수보다 큽니다.");
            } else if (input > ans) {
                System.out.println("입력하신 정수보다 작습니다.");
            }
        } while (input != ans);

        System.out.printf("정답입니다. %d회 만에 정답을 맞추셨습니다.", count);
        System.out.println();
    }

    /** Q4. 문자열에 포함된 문자 갯수 구하기 */
    public void countCharacterOccurrences() {
        System.out.println("========== Q4 ==========");
        String sInput;              // 입력 받을 문자열
        char cInput;                // 입력 받을 문자
        int charCount = 0;          // 포함된 문자 갯수

        Scanner sc = new Scanner(System.in);
        System.out.print("문자열 입력 : ");
        sInput = sc.nextLine();
        System.out.print("문자 입력 : ");
        cInput = sc.nextLine().charAt(0);

        if (!((cInput >= 'A' && cInput <= 'Z') || (cInput >= 'a' && cInput <= 'z'))) {
            System.out.println("영문자가 아닌 문자가 포함되어 있습니다.");
        } else {
            for (int i = 0; i < sInput.length(); i++) {
                if (sInput.charAt(i) == cInput) {
                    charCount++;
                }
            }
            System.out.println("포함된 갯수 : " + charCount);
        }

        System.out.println();
    }

}
