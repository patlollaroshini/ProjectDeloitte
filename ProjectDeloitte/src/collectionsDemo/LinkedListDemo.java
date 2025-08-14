package collectionsDemo;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {

	//Dynamic array store the collection of data
	//Accessing the data is slow,but manipulation is faster
	//doubly linked structure.
	
	//insertion
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
      LinkedList<Integer> lInt = new LinkedList<>();
      
      lInt.add(12);
      lInt.add(22);
      lInt.add(19);
      lInt.add(23);
      lInt.add(17);
      
      System.out.println(lInt);
      
      System.out.println(lInt.size());
      
      System.out.println("************");
      
      lInt.add(3,55);
      
      
      
      System.out.println(lInt);
      System.out.println(lInt.size());
      
      System.out.println("************");


      lInt.addFirst(1000);
      lInt.addLast(9000);
      

      System.out.println(lInt);
      System.out.println(lInt.size());
      
      lInt.removeFirst();
      lInt.removeLast();
      
      System.out.println(lInt);
      System.out.println(lInt.size());
      System.out.println("************");

      
       System.out.println(lInt.getFirst());
       System.out.println(lInt.getLast());
       
       System.out.println("************");

      
      Iterator<Integer> iterator = lInt.iterator();
      
      while(iterator.hasNext()) {
    	  System.out.println(iterator.next());
      }
      
      System.out.println("************");

      boolean contains =lInt.contains(57);
      System.out.println(contains);
      
      
      
      LinkedList<Employee> empList = new LinkedList<>();
      
      Employee emp1 = new Employee(101,"rosh",21,255.7);
      Employee emp2 = new Employee(102,"bittu",23,755.7);
      Employee emp3 = new Employee(103,"mom",46,155.7);
      Employee emp4 = new Employee(105,"dad",53,55.7);

      empList.add(emp1);
      empList.add(emp2);
      empList.add(emp3);
      empList.add(emp4);
      
      
      System.out.println(empList.size());
      
      Iterator<Employee> iterator1 = empList.iterator();
      
      while(iterator1.hasNext()) {
    	  Employee emp = iterator1.next();
//   	   System.out.println(iterator1.next());
   	System.out.println(emp.getEmpId());
    System.out.println(emp.getEmpName());
    System.out.println(emp.getAge());
    System.out.println(emp.getYearsofExp());
    System.out.println("-----");

      }

	}

}
