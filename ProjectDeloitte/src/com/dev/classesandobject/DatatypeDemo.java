package com.dev.classesandobject;

public class DatatypeDemo {
	
	static byte b=127 ;
	static short sh=32767;
	static int i= 20000;
	static long l=4000000;
	static float f=23.4f;
	static double d=455.67;
	static char c= 'R';
	static boolean b1= false;
	
	 byte b4;
	 short sh1;
	 int i1;
	 long l1;
	 float f1;
	 double d1;
	 char c1;
	 boolean b2;

	 Employee emp;
	 public static String str;
	 
	 public void demoMethod(int x,int y) {
		 int i;
		 int k;
		 System.out.println();
	 }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//DatatypeDemo obj = new DatatypeDemo();

		 System.out.println("Byte value: " + b);
	        System.out.println("Short value: " + sh);
	        System.out.println("Int value: " + i);
	        System.out.println("Long value: " + l);
	        System.out.println("Float value: " + f);
	        System.out.println("Double value: " + d);
	        System.out.println("Char value: " + c);
	        System.out.println("Boolean value: " + b1);
	        
	        DatatypeDemo obj=new DatatypeDemo();
	        System.out.println(obj.b4);
	        System.out.println(obj.sh1);
	        System.out.println(obj.i1);
	        System.out.println(obj.c1);
	        System.out.println(obj.b2);
	        System.out.println(obj.emp);
	        System.out.println(obj.str);

	}

}
