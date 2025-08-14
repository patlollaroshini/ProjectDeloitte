package collectionsDemo;

import java.util.Iterator;
import java.util.TreeSet;
import java.util.Comparator;

public class TreeSetDemo {

    // Elements are stored in sorted order
    // Two types of sorting: natural and custom
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(100);
        ts.add(200);
        ts.add(100); 
        ts.add(300);
        ts.add(50);

        System.out.println( ts);

        ts.remove(300);
        System.out.println( ts);
        ts.add(1300);
        ts.add(13354);
        ts.add(154030); 
        ts.add(6300);
        ts.add(4950);
        System.out.println( ts);


        Iterator<Integer> intIterator = ts.iterator();
        while (intIterator.hasNext()) {
            System.out.println(intIterator.next());
        }
        TreeSet<Employee> empSet = new TreeSet<>(Comparator.comparingInt(Employee::getEmpId));

        Employee emp1 = new Employee(101, "Roshini", 24, 4.5);
        Employee emp2 = new Employee(102, "Bittu", 30, 7.2);
        Employee emp3 = new Employee(103, "Lav", 29, 3.8);
        Employee emp4 = new Employee(104, "Dad", 26, 5.1);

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
