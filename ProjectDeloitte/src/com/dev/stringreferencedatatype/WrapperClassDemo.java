package com.dev.stringreferencedatatype;

public class WrapperClassDemo {

	
	//primitive data types :byte,short,int,long,double,char,boolean
	
	 //corresponding classes matching to each primitive data types
	
	//wrapper classes : Byte,Short,Integer,Long,Float,Double,Character,Boolean
	
	
	//Boxing :convert the primitive data type to an object reference data type
	
	//unboxing :convert the object reference data type to primitive data type
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method 

		
		int i=10; //i is variable
		
		Integer i2 = new Integer(i); //i1 is an object - Auto boxing
		System.out.println(i2);
		
		String string =i2.toString(); //convert an integer to string
		System.out.println(string);
		
		int intValue =i2.intValue(); //unboxing 
		System.out.println(intValue);
		
		int i3=i2;
		System.out.println(i3);
		
		int int1 = Integer.parseInt("1235");
		System.out.println(int1);
		
		int int2 = Integer.parseInt("a245"); //number format exception-rum time exception
		System.out.println(int2);
		
		//Thread.sleep(20000);
		
		
		


	}

}
