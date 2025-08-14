package com.dev.operators;

public class LogicalOperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    // && ,|| , ! 
		//true && true == true
		//false && false == false
		//true && false == false
		//false && true == false
		
		//true || true == true
	    //false || false == false
		//true || false == true
		//false || true ==true
		
		int a =10;
		int b =20;
		int c =30;
		
//		if(a>b && a>c) {
//			
//		}
		System.out.println((a<b) && (a<c));
		System.out.println((a<b) || (a<c));

		System.out.println((a>b) || (a<c));	
		System.out.println((a>b) && (a<c));
		
		System.out.println((a==b) && (a==c));
		System.out.println((a==b) || (a==c));
		
	    System.out.println((a==b));
        System.out.println(!(a==b));


	}

}
