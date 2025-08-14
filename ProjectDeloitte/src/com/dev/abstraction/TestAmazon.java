package com.dev.abstraction;

public class TestAmazon {
    public static void main(String[] args) {
        AmazonSeller seller = new AmazonSeller(0.05, 0.03); 
        seller.sellProduct(1000.0);
    }
}
