//package com.dev.encapsulation;
//
//import java.time.LocalDate;
//
//public class Employee {
//    // fields or attributes
//    private int empId;
//    private String empName;
//    private String designation;
//    private double salary;
//    private final String companyName = "Deloitte";
//    private int age;
//    private double bonus;
//    private LocalDate doj;
//
//    public void calculateBonus() {
//        if (salary < 500000) {
//            bonus = 0.02 * salary;
//        } else if (salary >= 500000 && salary < 800000) {
//            bonus = 0.05 * salary;
//        } else {
//            bonus = 0.06 * salary;
//        }
//    }
//
//    public double getBonus() {
//        return bonus;
//    }
//
//    public int getEmpId() {
//        return empId;
//    }
//
//    public void setEmpId(int empId) {
//        this.empId = empId;
//    }
//
//    public String getEmpName() {
//        return empName;
//    }
//
//    public void setEmpName(String empName) {
//        this.empName = empName;
//    }
//
//    public String getDesignation() {
//        return designation;
//    }
//
//    public void setDesignation(String designation) {
//        this.designation = designation;
//    }
//
//    public double getSalary() {
//        return salary;
//    }
//
//    public void setSalary(double salary) {
//        this.salary = salary;
//    }
//
//    public String getCompanyName() {
//        return companyName;
//    }
//
//    public void setAge(int age) {
//        if (age >= 20 && age <= 60) {
//            this.age = age;
//        } else {
//            System.out.println("incorrect age entered");
//        }
//    }
//
//    public int getAge() {
//        return age;
//    }
//
//    public LocalDate getDoj() {
//        return doj;
//    }
//
//    public void setDoj(LocalDate doj) {
//        this.doj = doj;
//    }
//
//    public void viewDetails() {
//        System.out.println("Emp Id : " + empId +
//                "\nEmpName : " + empName +
//                "\nDesignation : " + designation +
//                "\nSalary : " + salary +
//                "\nAge : " + age +
//                "\nCompanyName : " + companyName +
//                "\nDOJ : " + doj +
//                "\nBonus : " + bonus);
//    }
//    
//
//    public Employee(int empId, String empName, String designation, double salary, int age) {
//        this.empId = empId;
//        this.empName = empName;
//        this.designation = designation;
//        this.salary = salary;
//        if (age >= 20 && age <= 60) {
//            this.age = age;
//        }
//    }
//}





//package com.dev.encapsulation;
//
//public class Employee {
//	private int empId;
//	private String empName;
//	private int age;
//	private final String companyName="Deloitte";
//	private double salary;
//	private String designation;
//	public Employee()
//	{
//		this.empId=111;
//	}
//	public Employee(String empName)
//	{
//		this();
//		this.empName=empName;
//	}
//	public Employee(int age,double salary,String designation)
//	{
//		this("Amruth");
//		this.age=age;
//		this.salary=salary;
//		this.designation=designation;
//	}
//	public void setAge(int age)
//	{
//		if(age>=20 && age<=60) {
//			this.age=age;
//		}else {
//			System.out.println("Incorrect age::");
//		}
//	}
//	public double getBonus()
//	{
//		double sal=this.salary;
//		if(sal<=500000) {
//		return sal+sal*0.02;
//		}else if(sal>500000 && sal<=800000) {
//			return sal+sal*0.05;
//		}else {
//			return sal+sal*0.06;
//		}
//	}
//	public void viewDetails()
//	{
//		System.out.println(empId+" "+empName+" "+age+" "+salary+" "+companyName+" "+getBonus()+" "+designation);
//	}
//	
//}