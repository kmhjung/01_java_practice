package com.ohgiraffers.level02.normal;

public class Application01 {

    public static void main(String[] args) {

        /* Q1 */

        RandomMaker randomMaker = new RandomMaker();

        int random1 = randomMaker.generate();
        System.out.println("1 ~ 100 난수 : " + random1);
        int random2 = randomMaker.generateInRange(50, 60);
        System.out.println("50 ~ 60 난수 : " + random2);


        /* Q2 */

        int max = Math.max(20, 35);
        int min = Math.min(20, 35);
        int abs = Math.abs(-17);
        double pow = Math.pow(2, 10);
        double sqrt = Math.sqrt(81);

        System.out.println("max(20, 35) : " + max);
        System.out.println("min(20, 35) : " + min);
        System.out.println("abs(-17) : " + abs);
        System.out.println("pow(2, 10) : " + pow);
        System.out.println("sqrt(81) : " + sqrt);

    }

}
