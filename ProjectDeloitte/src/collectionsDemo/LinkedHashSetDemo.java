package collectionsDemo;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

    public static void main(String[] args) {
        LinkedHashSet<Integer> lhSet = new LinkedHashSet<>();
        lhSet.add(100);
        lhSet.add(200);
        lhSet.add(100); 
        lhSet.add(300);
        lhSet.add(400);

        System.out.println(lhSet);
        
        lhSet.remove(300);
        System.out.println(lhSet);

        Iterator<Integer> intIterator = lhSet.iterator();
        while (intIterator.hasNext()) {
            System.out.println(intIterator.next());
        }

        LinkedHashSet<Employee> empSet = new LinkedHashSet<>();

        Employee emp1 = new Employee(101, "Roshini", 24, 4.5);
        Employee emp2 = new Employee(102, "Bittu", 30, 7.2);
        Employee emp3 = new Employee(103, "Lav", 29, 3.8);
        Employee emp4 = new Employee(104, "Dad", 26, 5.1);

        empSet.add(emp1);
        empSet.add(emp2);
        empSet.add(emp3);
        empSet.add(emp4);
        empSet.add(emp1); 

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
