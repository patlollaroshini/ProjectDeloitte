package com.dev.stringreferencedatatype;

//string a class in java,reference data type
//variable decalred as string sequence of cahrts,words,staements
//string is a final class:preventing the class from inheritance

//string is imutable
//String str="Smith";


public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String str ="Welcome";  //literals :stores in string constant pool
		
        //new string object will be created in the memory
        String str1 = new String();
        str1="Hello";
         
        String str2 = new String("Welcome to deloitte");
        
        System.out.println(str.length());

        char charAt = str.charAt(3);	
        System.out.println(charAt);
        
        int compareTo = str.compareTo(str2);
        System.out.println(compareTo);
        
        str =str.concat(str1); //since the string is immutable any aggregation performed should be reassigned to the same object or new object
        System.out.println(str);
        
        String substring = str2.substring(10);
        System.out.println(substring);
      
        System.out.println(str2.substring(5,11));
        
        String str4 = "               Deloitte         ";
        System.out.println(str4.stripLeading());
        System.out.println(str4.stripTrailing());

        System.out.println(str4.strip());
       
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
        
        
        String s="Deloitte";
        String s1=new String("Deloitte");
        
        System.out.println(s == s1);
        System.out.println(s.equals(s1));
        System.out.println(s.equalsIgnoreCase(s1));
        
        System.out.println(s.endsWith(s1));
        System.out.println(s.replace("t", "TT"));
        
        
        
        System.out.println("*********");
        
        
        String str5= "Welcome to Deloitte 2025 !!!";

        
        System.out.println("Is string all uppercase? " + str5.equals(str5.toUpperCase()));
        System.out.println("Uppercase letters count: " + str5.chars().filter(Character::isUpperCase).count());
        System.out.println("Lowercase letters count: " + str5.chars().filter(Character::isLowerCase).count());
        System.out.println("Digits count: " + str5.chars().filter(Character::isDigit).count());
        System.out.println("Spaces count: " + str5.chars().filter(Character::isSpaceChar).count());
        
        System.out.println(str5.length()
        	    - str5.chars().filter(Character::isUpperCase).count()
        	    - str5.chars().filter(Character::isLowerCase).count()
        	    - str5.chars().filter(Character::isDigit).count()
        	    - str5.chars().filter(Character::isSpaceChar).count());

	}

}
