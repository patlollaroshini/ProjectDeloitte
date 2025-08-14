package com.dev.modifiers;

public class PrivateAMDemo {
	private PrivateAMDemo() {
		
	}

	private int var;

	private void method1() {
		System.out.println("private method");
	}
	
	public static void main(String[] args) {
		PrivateAMDemo privateObj = new PrivateAMDemo();
		privateObj.var =10;
		
	}
	
}
