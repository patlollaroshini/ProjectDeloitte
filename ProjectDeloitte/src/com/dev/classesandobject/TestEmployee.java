package com.dev.classesandobject;

public class TestEmployee {
    public static void main(String[] args) {
       //aasiging a value using a reference variable
    	Employee emp = new Employee();
        emp.empId = 222;
        emp.empName = "Roshini";
        emp.viewEmpdetails();

        Employee emp1 = new Employee();
        emp1.empId = 333;
        emp1.empName = "Reddy";
        emp1.viewEmpdetails();
//       System.out.println( DatatypeDemo.str);
  
      // assigning value using constrctuor
       Employee emp2 = new Employee(555);
       System.out.println(emp2.empId);
       emp2.viewEmpdetails();
    }
    
}
