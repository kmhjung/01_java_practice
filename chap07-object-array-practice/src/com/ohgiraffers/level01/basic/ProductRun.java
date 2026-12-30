package com.ohgiraffers.level01.basic;

public class ProductRun {

    public static void main(String[] args) {

        Product[] products = new Product[3];
        int priceSum = 0;

        products[0] = new Product("상품1", 1000);
        products[1] = new Product("상품2", 2000);
        products[2] = new Product("상품3", 3000);

        for (int i = 0; i < products.length; i++) {
            priceSum += products[i].getPrice();
        }

        System.out.println("총 가격 : " + priceSum);

    }

}
