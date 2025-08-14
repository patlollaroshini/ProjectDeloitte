package com.dev.work;

public class Student {
    String name;
    int age;
    String major;

    // Default constructor
    Student() {
        this("Unknown");
    }

    // Constructor with name
    Student(String name) {
        this(name, 0);
    }

    // Constructor with name and age
    Student(String name, int age) {
        this(name, age, "undeclared");
    }

    // Constructor with name, age, and major
    Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }

    void displayStudent() {
        System.out.println("Name: " + name + "\nAge: " + age + "\nMajor: " + major + "\n");
    }
}
