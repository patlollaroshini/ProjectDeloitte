package collectionsDemo;

import java.util.List;
import java.util.Vector;

public class VectorDemo {

	//thread-safe low performance
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
       // Vector<Integer> vInt = new Vector<>();
		//upcasting
        List<Integer> vInt = new Vector<>();
        
        vInt.add(10);
        vInt.add(100);
        vInt.add(1000);
        vInt.add(10000);
        vInt.add(100000);

        System.out.println(vInt.size());
        System.out.println(vInt);
        
        for(Integer i:vInt) {
        	System.out.println(i);
        }
        System.out.println("-------");
//        vInt.firstElement();
//        System.out.println(  vInt.firstElement());
       
        
        
        
        
        
        
        
	}
	
	
	

}
