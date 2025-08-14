package com.dev.stringreferencedatatype;

public class StringBufferAndBuilder {

	//StringBuffer & StringBuilder- Mutable
	
	//StringBuffer - used in thread -safe and synchronized : performance is low
	//StringBuilder :used in non thread safe mode :performance is high..
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuffer strBuffer = new StringBuffer("Welcome");
		System.out.println(strBuffer.append("Deloitte"));
		
		
		StringBuilder strBuilder = new StringBuilder("Welcome");
		System.out.println(strBuilder.append("Deloitte"));
	
		System.out.println(strBuilder.reverse());

		
	}

}
