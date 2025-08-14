package com.dev.modifiers;

public class TestAMDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo demoObj = new Demo();
        demoObj.var=10;
        demoObj.method1();
        Demo.method2();
        Demo.var1=200;
        
        ProtectedAMDemo protectedObj = new ProtectedAMDemo();
        protectedObj.var=200;
        protectedObj.method1();
	}

}
