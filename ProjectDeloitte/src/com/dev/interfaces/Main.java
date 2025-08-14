package com.dev.interfaces;

public class Main{
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020);
        car.rent();
        car.insure();

        Bike bike = new Bike("Yamaha", 2022);
        bike.rent();
        bike.insure();
    }
}

