package com.ohgiraffers.level02.normal;

public class AthleteRun {

    public static void main(String[] args) {

        Athlete[] athletes = new Athlete[3];
        int maxRecord = 0;

        athletes[0] = new Athlete("선수1", 10);
        athletes[1] = new Athlete("선수2", 20);
        athletes[2] = new Athlete("선수3", 15);

        for (int i = 0; i < athletes.length; i++) {
            if (maxRecord < athletes[i].getRecord()) {
                maxRecord = athletes[i].getRecord();
            }
        }

        System.out.println("최고 기록 : " + maxRecord);

    }

}
