package com.dev.modifiers;


class Demo{
	
	public Demo(){
		System.out.println("I am a default constructor");
	}
	
	//default variable
	int var;
	static int var1;
	
	void method1() {
		System.out.println("I am default non static method" + var);
		System.out.println("I am default non static method" + var1);

	}
	
	static void method2() {
		System.out.println("I am default static method" + var1);
	}
}



public class DefaultAM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Demo demoObj = new Demo();
         demoObj.var=10;
         demoObj.method1();
         Demo.method2();
	}

}
