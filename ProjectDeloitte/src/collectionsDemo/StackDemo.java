package collectionsDemo;

import java.util.Stack;

public class StackDemo {

	//extends the vector class:inherits the synchronized methods : this makes it a thread
	//low performance
	//linear data structure:  LIFO Last in first out
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Stack<Integer> sInt = new Stack<>();
       
       sInt.add(10);
       sInt.add(20);
       sInt.add(30);
       sInt.add(40);

       System.out.println(sInt);
       sInt.push(50);
       System.out.println(sInt);
       
       Integer peek= sInt.peek();
       System.out.println(peek);
       
       sInt.pop();
       System.out.println(sInt);

       boolean empty =sInt.isEmpty();
       System.out.println(empty);
      
       int search =sInt.search(40);
       System.out.println(search);
      
       sInt.clear();
       System.out.println(sInt);


	}

}
