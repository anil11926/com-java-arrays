package com.java.oop.arrays;

public class ArrayCodingQuestions {
    public static int findhighestprice(int[] productPrices) {

        int maxPrice = productPrices[0];
        for (int i = 1; i < productPrices.length; i++) {
            if (productPrices[i] > maxPrice) {
                maxPrice = productPrices[i];
            }
        }
        return maxPrice;
    }
        public static void main(String[] args) {
            int[] prices = {20,50,80,30,40};

            int maxPrice = findhighestprice(prices);

            System.out.println("Highest price: " + maxPrice);

    }

}


