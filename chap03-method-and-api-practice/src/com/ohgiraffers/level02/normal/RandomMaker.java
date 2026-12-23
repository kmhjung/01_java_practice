package com.ohgiraffers.level02.normal;

public class RandomMaker {

    public int generate() {
        int random = (int) ( Math.random() * 100 + 1 );
        return random;
    }

    public int generateInRange(int min, int max) {
        int random = (int) ( Math.random() * (max - min + 1) + min );
        return random;
    }

}
