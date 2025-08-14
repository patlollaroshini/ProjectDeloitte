package com.dev.arrays;

import java.util.Arrays;

public class SingleDimesionArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int arr[]=new int[4];
       arr[0]=100;
       arr[1]=200;
       arr[2]=300;
       arr[3]=400;
       System.out.println(arr.length);
       
       for(int i=0;i<arr.length;i++) {
    	   System.out.println(arr[i]);
    	      
       }
       
       String names[] = new String[3];
		names[0] = "Roshini";
		names[1] = "Reddy";
		names[2] = "Patlolla";
		
		System.out.println("\nString array length: " + names.length);
		Arrays.sort(names);

		for (int i = 0; i < names.length; i++) {
			System.out.println("names[" + i + "] = " + names[i]);
		}
	}

}
