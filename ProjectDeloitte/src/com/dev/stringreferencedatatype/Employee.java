package com.dev.stringreferencedatatype;

public class Employee {
	
    //instance variable
	private int empId;
	private String empName;
	private final String companyName = "Deloitte"; //string literals
	private int age;
    private double yearsofExp;	
    
    //static variable
	private static double baseSalary=5.5;
	
	//non static method
	public double getSalary() {
		double mulConst =1.5;  //local variable
		return (baseSalary + mulConst* yearsofExp);
	}
	
	public void displayDetails() {
		System.out.println(empId);
		System.out.println(empName);

	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int num1=10;
     int num2=20;
     
     Employee emp;
     //object creation 
     Employee emp1 = new Employee();
     emp1.empId=111;
     emp1.empName ="Smith";
     emp1.displayDetails();
     
     Employee emp2 = new Employee();
     emp2.empName="Smith";
     emp2.getSalary();
     
	}

}
