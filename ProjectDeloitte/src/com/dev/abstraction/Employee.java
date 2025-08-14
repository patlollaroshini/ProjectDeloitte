package com.dev.abstraction;

public abstract class Employee {
private String name;
private String employeeId;

public Employee(String name,String employeeId) {
	this.name=name;
	this.employeeId=employeeId;
}

public String getName() {
	return name;
}

public String getEmployeeId() {
	return employeeId;
}

//abstract method
public abstract double calculateSalary();

//non abstract
public void downloadPayslip() {
	System.out.println("PaySlip for employee:" + name +employeeId);
	System.out.println("Salary:" + calculateSalary());
}

}
