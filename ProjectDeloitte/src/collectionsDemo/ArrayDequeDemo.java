package collectionsDemo;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
	
	//Implementation of DeQue:double ended queue
	//Queue follows FIFO:first in first out
    //DeQue is extending queue interface
	//higher in performance compared to linkedlist & stacks
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         ArrayDeque<Integer> arrDeque = new ArrayDeque<>();
         arrDeque.add(100);
         arrDeque.add(200);
         arrDeque.add(300);
         arrDeque.add(400);
         System.out.println(arrDeque);
         
         arrDeque.remove();    
         System.out.println(arrDeque);
         
         arrDeque.addFirst(1000);
         System.out.println(arrDeque);
         
         arrDeque.addLast(9000);
         System.out.println(arrDeque);
         
         boolean a2 =arrDeque.contains(400);
         System.out.println(a2);

        // arrDeque.clear();
         System.out.println(arrDeque);
       int peek=  arrDeque.peekLast();
         System.out.println(peek);
         
         
	}

}
