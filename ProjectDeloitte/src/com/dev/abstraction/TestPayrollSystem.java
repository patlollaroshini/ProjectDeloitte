package com.dev.abstraction;

public class TestPayrollSystem {
    public static void main(String[] args) {
        Employee emp1 = new FullTimeEmployee("Ravi", "FT101", 50000);
        Employee emp2 = new PartTimeEmployee("Roshini", "PT201", 500, 40);

        emp1.downloadPayslip();
        emp2.downloadPayslip();
    }
}