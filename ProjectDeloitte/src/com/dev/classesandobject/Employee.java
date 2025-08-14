package com.dev.classesandobject;

public class Employee {
	

	int empId;
	String empName;

	public Employee() {
		System.out.println("default constructor");
	}
	
	public Employee(int empId) {
		this.empId=empId;
	}
	
	
	
	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}

	public void viewEmpdetails() {
		System.out.println(empId + ":" + empName);
		
	}
	
}
