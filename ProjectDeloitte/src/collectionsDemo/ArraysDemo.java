package collectionsDemo;

import java.util.ArrayList;
import java.util.Arrays;

public class ArraysDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         int[] array = {1,2,8,10,23,45,3,4,65,6};
         int[] array1 = {1,2,8,10,23,45,3,4,65,6};

         boolean equals = Arrays.equals(array, array1);
         System.out.println(equals);

         Arrays.sort(array);  //sorting
         for(int i:array) {
         System.out.println(i);
         
         }
        int[] copyArray = Arrays.copyOf(array1, array1.length);
        //System.out.println(Arrays.asList(copyArray));
        
        //Arrays.sort(copyArray);  //sorting
        for(int i:copyArray) {
        System.out.println(i);
        }
	ArrayList<Integer> al = new ArrayList<>();

	
	}

}
