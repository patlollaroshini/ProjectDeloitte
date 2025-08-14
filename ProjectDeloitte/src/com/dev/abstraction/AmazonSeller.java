package com.dev.abstraction;

public class AmazonSeller extends Amazon {
    private double sellerDiscount;
    private double primeDiscount;

    public AmazonSeller(double sellerDiscount, double primeDiscount) {
        this.sellerDiscount = sellerDiscount;
        this.primeDiscount = primeDiscount;
    }

    @Override
    void sellProduct(double price) {
        // Total discount = Amazon discount + seller discount + prime discount
        double totalDiscount = (price * getAmazonDiscount()) + (price * sellerDiscount) + (price * primeDiscount);
        double amount = price - totalDiscount;
        System.out.println("Amount to be paid after all discounts: ₹" + amount);
    }
}
