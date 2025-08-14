package collectionsDemo;

public class Employee {
	
    //instance variable
	 private int empId;
	 private String empName;
	 private int age;
     private double yearsofExp;
    
	public Employee(int empId, String empName, int age, double yearsofExp) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.age = age;
		this.yearsofExp = yearsofExp;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getYearsofExp() {
		return yearsofExp;
	}

	public void setYearsofExp(double yearsofExp) {
		this.yearsofExp = yearsofExp;
	}	
    
	
	public int compareTo(Employee o) {
		if(this.empId > o.empId)
			return -1;
		else if(this.empId  < o.empId)
			return 1;
		else return 0;
	}
    

}
