package com.ohgiraffers.level01.basic;

import java.util.Scanner;

public class BasicQuestionAns {

    /** Q1 */
    public void printArrayInOrder() {
        System.out.println("========== Q1 ==========");

        int[] arr = {1, 2, 3 ,4, 5};

        System.out.print("저장된 값 : ");
        for(int i : arr) {
            System.out.print(i + " ");
        }

        System.out.println();
    }

    /** Q2 */
    public void printArrayForward() {
        System.out.println("========== Q2 ==========");

        int[] arr = {1, 2, 3, 4, 5};

        System.out.print("저장된 값 (거꾸로) : ");
        for (int i = (arr.length - 1); i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    /** Q3. */
    public void practiceArrayDeclaration() {
        System.out.println("========== Q3 ==========");

        int [] nums = {10, 20, 30, 40, 50};
        int[] empty = new int[3];
        String[] names = new String[3];

        System.out.print("ums : ");
        for(int i : nums) {
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.print("int : ");
        for(int i : empty) {
            System.out.print(i + " ");
        }

        System.out.println();
        System.out.print("names : ");
        for(String i : names) {
            System.out.print(i + " ");
        }

        System.out.println();
    }

}
