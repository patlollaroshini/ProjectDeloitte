package com.dev.constructorChaining;

// constructor Chaining
public class Emp {

	  String empName;
	  int empId;
	  String designation;
	  int phNo;
	  String address;
	  Emp(String emp_name,int emp_id){
		  empName=emp_name;
		  empId=emp_id;
	      System.out.println("Emp Name:" + empName + "\nEmpId :" +empId);
	  }
	
	  Emp(String emp_designation){
		  this("Roshini",552);
		  designation=emp_designation;
		  System.out.println("Emp Designation:" + designation);
	  }
	  
	  Emp(int emp_phNo,String emp_address)
	  { 
		 this("Doctor");
		 phNo=emp_phNo;
	     address=emp_address;
	     System.out.println("Emp PhoneNo: "+ phNo + "\nEmp Addresss:" +address);
		  
	  }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // Emp emp=new Emp("Roshini", 2002);
        // Emp emp1=new Emp("Doctor");
         Emp emp2=new Emp(1322443,"kk nagar");
         //System.out.println("Emp Name:" + emp.empName + "\nEmpId :" +emp.empId);
	}

}
