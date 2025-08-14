package collectionsDemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class ArrayListEmp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList arrList = new ArrayList<>();

		arrList.add(10);
		arrList.add("Roshini");
		arrList.add(true);
		arrList.add(23.45);
	//	System.out.println(arrList);

		ArrayList<Employee> arrEmp = new ArrayList<>();
		Employee emp1 = new Employee(111, "rosh", 24, 456669.86);
		Employee emp2 = new Employee(222, "lav", 45, 56697.800);
		Employee emp3 = new Employee(3333, "dad", 54, 434569.86);
		Employee emp4 = new Employee(111, "ash", 213, 14569.86);
		Employee emp5 = new Employee(221, "ciddu", 233, 569.86);
		Employee emp6 = new Employee(221, "sath", 23, 569.86);

		arrEmp.add(emp1);
		arrEmp.add(emp2);
		arrEmp.add(emp3);
		arrEmp.add(emp4);
		arrEmp.add(emp5);
		arrEmp.add(emp6);

	//	System.out.println(arrEmp);

		Iterator<Employee> iterator = arrEmp.iterator();

		while (iterator.hasNext()) {
			Employee next = iterator.next();
			System.out.println(next.getEmpId());
			System.out.println(next.getEmpName());
			System.out.println(next.getAge());
			System.out.println(next.getYearsofExp());

		}

		Comparator<Employee> emp = new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				
//					if(o1.getEmpId() > o2.getEmpId())
//						return 1;
//					else if(o1.getEmpId()  < o2.getEmpId())
//						return -1;
//					else return 0;
				
				return o1.getEmpName().compareTo(o2.getEmpName());
				}
			    
		};         // anonymous class
		
		System.out.println("^^^^^^^^^^^^");
				// return o1.getEmpName().compareTo(o2.getEmpName());

		 

		Collections.sort(arrEmp, emp);
		
		
		for (Employee e : arrEmp) {
			System.out.println(e.getEmpId());
			System.out.println(e.getEmpName());
			System.out.println(e.getAge());
			System.out.println(e.getYearsofExp());
			System.out.println("---------------");
		}
		
		
		
		
	 // Collections.sort(new,SortByEmpId);
		arrEmp.sort(new SortByEmpId());

		System.out.println(arrEmp);

		
	Iterator<Employee> iterator1 = arrEmp.iterator();

		while (iterator1.hasNext()) {
			Employee next = iterator1.next();
			System.out.println(next.getEmpId()+ " " + next.getEmpName());
//			System.out.println(next.getEmpName());
//			System.out.println(next.getAge());
//			System.out.println(next.getYearsofExp());

		}

	}

}
