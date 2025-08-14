package com.dev.inheritance;

//PARENT CLASS
//ClassA is parent to classB
class ClassA{
 int i=10;
 public ClassA() {
	 System.out.println("I am default constructor of Class A");
 }
	public void parentMethod() {
		System.out.println("Class A -Parent Method");
		
	}
}

//Child class
//is-a relationship:extends
//classB is a child to classA
class ClassB extends ClassA{
	int j=20;
	
	public ClassB() {
		 super(); // call the constructor of parent class
		 System.out.println("I am default constructor of Class B");

	}
	public void childMethod() {
		parentMethod();
		System.out.println("Class B- Child Method");
	}
	public void addition() {
		System.out.println(i+j);
	}
}

public class SimpleInheritance {

	public static void main(String[] args) {
     //obj has a relationship with classA
		ClassA obj = new ClassA();
		obj.parentMethod();
		
		System.out.println("*******");
		ClassB objB = new ClassB();
		objB.childMethod();
		objB.parentMethod(); //super class method
		//objB.toString()
        objB.addition();
			
	}

}
