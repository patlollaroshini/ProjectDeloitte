package com.dev.operators;

public class UnaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		// (),!,++,--
		
		int a=10;
		//System.out.println(-a);
		a=a++; //post increment
		System.out.println(a);
		
		a = ++a;
		System.out.println(a);

		int x=10;
		int res = --x+x---x+--x;
		
		System.out.println(res);
		System.out.println(x);
		
		int res1=x+++-x++-x--;
		
		System.out.println(res1);
		System.out.println(x);
	}

}
