package com.dev.operators;

public class ConditionalStatements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    //if,if else,if else ladder,nested if
		//System.out.println(true+10);
		int a=10;
		int b=20;
		int c=30;
		
		String ans =(a>=100) ? "Pass" :"Fail" ;
		System.out.println(ans);
		int res = (a>b) ? (a>c ? a : c) : (b>c ? b:c) ;
		System.out.println(res);
		
		String res1= (a>b) ?
				(a>c ? "a is largest" : "c is largest") :
					(b>c ? "b is largest" :"c is largest");
		System.out.println(res1);
	}

}
