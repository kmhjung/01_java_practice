package com.ohgiraffers.level03.hard;

import java.util.Scanner;

public class ScannerNextNextLine {

    public void nextNextLine() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("나이를 입력하세요 : ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("이름을 입력하세요 : ");
        String name = scanner.nextLine();

        System.out.print("좋아하는 색을 한 단어로 입력하세요 : ");
        String color = scanner.next();

        System.out.println("나이 : " + age);
        System.out.println("이름 : " + name);
        System.out.println("좋아하는 색 : " + color);

    }

}
