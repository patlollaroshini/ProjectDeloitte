package com.dev.interfaces;

public class Vehicle {
    String brand;
    int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public void rent() {
        System.out.println(brand +  + year + " is rented.");
    }
}

