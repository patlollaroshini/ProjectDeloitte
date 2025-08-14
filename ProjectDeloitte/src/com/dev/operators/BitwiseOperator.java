package com.dev.operators;

public class BitwiseOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       //&, | , ^, ~
		
	 int a = 10; // 1010 
	 int b = 15; // 1111
	 System.out.println(a&b);
	 System.out.println(a|b);
	 
	 System.out.println(a ^ b);
	 System.out.println(~a);
     
	 //left shift : 
	  System.out.println(a<<2);
	  System.out.println(a>>2);
	  
	  int z = -10;
	  System.out.println(z>>>1);

	}
}
