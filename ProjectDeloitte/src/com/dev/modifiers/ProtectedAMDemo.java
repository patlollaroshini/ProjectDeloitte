package com.dev.modifiers;

public final class ProtectedAMDemo {

	protected ProtectedAMDemo() {
		System.out.println();
	}
	 protected int var;
	 
	protected void method1() {
		System.out.println();
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      ProtectedAMDemo protectedObj = new ProtectedAMDemo();
      protectedObj.var=200;
      protectedObj.method1();
	}

}
