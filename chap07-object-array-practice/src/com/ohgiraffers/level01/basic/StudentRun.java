package com.ohgiraffers.level01.basic;

public class StudentRun {

    public static void main(String[] args) {

        Student[] students = new Student[]{
                new Student("학생1", 90),
                new Student("학생2", 80),
                new Student("학생3", 70)
        };

        for (int i = 0; i < students.length; i++) {
            System.out.printf("이름 : %s, 점수 : %d\n",
                    students[i].getName(), students[i].getScore());
        }

    }

}
