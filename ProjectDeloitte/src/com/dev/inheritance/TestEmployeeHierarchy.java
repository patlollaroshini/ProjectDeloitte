//package com.dev.inheritance;
//
//public class TestEmployeeHierarchy {
//
//    public static void main(String[] args) {
//
//        Employee emp1 = new Manager("Ravi", 80000, 5);
//        Employee emp2 = new Developer("Roshini", 60000, "Java");
//        Employee emp3 = new Manager("Anil", 95000, 8);
//        Employee emp4 = new Developer("Priya", 70000, "Python");
//        Employee emp5 = new Developer("Suresh", 55000, "C++");
//
//        Employee[] employees = { emp1, emp2, emp3, emp4, emp5 };
//
//        for (Employee emp : employees) {
//            System.out.println(emp.getName() + " Bonus: ₹" + emp.calculateBonus());
//        }
//    }
//}

package com.dev.inheritance;

public class TestEmployeeHierarchy {

    public static void main(String[] args) {

        Manager m1 = new Manager("Ravi", 80000, 5);
        System.out.println(m1.getName() + " Bonus: ₹" + m1.calculateBonus());

        Developer d1 = new Developer("Roshini", 60000, "Java");
        System.out.println(d1.getName() + " Bonus: ₹" + d1.calculateBonus());

        Manager m2 = new Manager("Anil", 95000, 8);
        System.out.println(m2.getName() + " Bonus: ₹" + m2.calculateBonus());

        Developer d2 = new Developer("Priya", 70000, "Python");
        System.out.println(d2.getName() + " Bonus: ₹" + d2.calculateBonus());

        Employee emp = new Developer("Suresh", 55000, "C++");
        System.out.println(emp.getName() + " Bonus (via upcasting): ₹" + emp.calculateBonus());
    }
}
