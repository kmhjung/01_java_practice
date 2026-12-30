package com.ohgiraffers.level03.hard;

public class Book {

    private String title;
    private String author;
    private int price;

    public Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void bookPrint() {
        System.out.println("제목 : " + title);
        System.out.println("저자 : " + author);
        System.out.println("가격 : " + price);
    }
}
