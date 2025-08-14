package com.dev.interfaces;

public interface Bank {
	

    //any variable declared inside an interface is implicitly marked as static and final
	int minBalance=1000; //static and final 
	//abstract methods
	public void credit(); //
	public void debit();
	public void calcInterest();
	
	
	//we cannot override the static method too
	public static void staticMethodDemo() {
		System.out.println("I am a static method inside bank interface");
		
	}
	
	public static void DefaultMethodDemo() {
		System.out.println("I am a default method inside bank interface");
		
	}
	
}
