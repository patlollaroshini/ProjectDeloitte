package com.dev.javautilsdemo;

import java.util.StringTokenizer;

public class StringTokenizerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String str ="Welcome to Deloitee !!!";
        StringTokenizer tokens = new StringTokenizer(str);  //space is considered as default delimiter
        System.out.println("Total no of tokens are: " + tokens.countTokens());

        while(tokens.hasMoreElements()) {
        	System.out.println(tokens.nextToken());
        	
        	
        }
        System.out.println("___________");
        StringTokenizer tokens1 = new StringTokenizer(str,"e");
        System.out.println("Total no of tokens are: " + tokens1.countTokens());

        while(tokens1.hasMoreElements()) {
        	System.out.println(tokens1.nextToken());
        	 	
        }
        System.out.println("___________");

        
        StringTokenizer tokens2= new StringTokenizer(str,"e",true);
        System.out.println("Total no of tokens are: " + tokens2.countTokens());
    
        while(tokens2.hasMoreElements()) {
        	System.out.println(tokens2.nextToken());
        	 	
        }
        
	}

}
