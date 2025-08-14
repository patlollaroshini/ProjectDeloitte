package com.dev.polymorphism;

public class ThisMethod {
	
	int val1;
	int val2;
	
	
	
	public ThisMethod(int v1) {
	  this.val1= v1;
	  System.out.println("Single arg constructor for val1");
	}
	
	public ThisMethod(int v1,int v2) {
		  this(v1); //invoke the constructor ThisMethod(int v1)
		  this.val2=v2;
		  System.out.println("two arg constructor for val1 & val2 through constrctir chaning");
		}

	//non static method
	void display() {
		System.out.println("Welcome to deloitte");
	}
	
	void invoke() {
		this.display();
		//method1();
	}
	
	static void method1() {
		System.out.println("I am static method");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//      ThisMethod obj = new ThisMethod();
//      obj.invoke();
	}

}
