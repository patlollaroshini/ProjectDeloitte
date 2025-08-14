package com.dev.interfaces;

public class Bike extends Vehicle implements Insurable {

    public Bike(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void insure() {
        System.out.println("Bike insurance done for " + brand);
    }
}
