package com.dev.stringreferencedatatype;

class Car {
    private String company;
    private String model;
    private String engineVersion;
    private String carType;

    // Constructor 1: Car(company)
    Car(String company) {
        this.company = company;
    }

    // Constructor 2: Car(company, carType)
    Car(String company, String carType) {
        this.company = company;
        this.carType = carType;
    }

    // Constructor 3: Car(engineVersion, carType)
    Car(String engineVersion, String carType, boolean isEngine) {
        this.engineVersion = engineVersion;
        this.carType = carType;
    }

    // Override toString method
    @Override
    public String toString() {
        return "Company: " + company + ", Model: " + model + 
               ", EngineVersion: " + engineVersion + ", CarType: " + carType;
    }

    public static void main(String[] args) {
        Car c1 = new Car("Toyota");
        Car c2 = new Car("Hyundai", "SUV");
        Car c3 = new Car("V8", "Sedan", true);

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}

