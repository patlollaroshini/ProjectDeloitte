package com.dev.abstraction;

public class FullTimeEmployee extends Employee{
private double monthlySalary;

public double getMontlySalary() {
	return monthlySalary;
}

public FullTimeEmployee(String name,String employeeId,double montlySalary) {
	super(name,employeeId);
	this.monthlySalary = montlySalary;
	
}

@Override
public double calculateSalary() {
	// TODO Auto-generated method stub
	return monthlySalary;
}

}
