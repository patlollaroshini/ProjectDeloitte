package collectionsDemo;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	//contains unique values and no duplicates values are allowed
	//order of value : may or might not maintain the order
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         HashSet<Integer> hs = new HashSet<>();
         hs.add(100);
         hs.add(200);
         hs.add(100);
         hs.add(300);
         System.out.println(hs);
         
         hs.remove(300);
         System.out.println(hs);
         
         hs.add(1030);
         hs.add(2010);
         hs.add(12300);
         hs.add(30067);
         System.out.println(hs);
         
         Iterator<Integer >iterator = hs.iterator();
         while(iterator.hasNext()) {
        	 System.out.println(iterator.next());
         }
         

         HashSet<Employee> empSet = new HashSet<>();

         Employee emp1 = new Employee(101, "Roshini", 24, 4.5);
         Employee emp2 = new Employee(102, "bittu", 30, 7.2);
         Employee emp3 = new Employee(103, "lav", 29, 3.8);
         Employee emp4 = new Employee(104, "dad", 26, 5.1);

         empSet.add(emp1);
         empSet.add(emp2);
         empSet.add(emp3);
         empSet.add(emp4);
         empSet.add(emp1);

         System.out.println(empSet.size());

         Iterator<Employee> empIterator = empSet.iterator();
         while (empIterator.hasNext()) {
             Employee emp = empIterator.next();
             System.out.println("EmpId: " + emp.getEmpId());
             System.out.println("EmpName: " + emp.getEmpName());
             System.out.println("Age: " + emp.getAge());
             System.out.println("Years of Experience: " + emp.getYearsofExp());
             System.out.println("--------------");
         }

	}

}
