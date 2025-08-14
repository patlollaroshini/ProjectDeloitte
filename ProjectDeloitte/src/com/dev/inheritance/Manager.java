package com.dev.inheritance;

public class Manager extends Employee {
    private int teamSize;

    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10 + (teamSize * 1000); 
    }
}



//package com.dev.inheritance;
//
//public class Manager extends Employee{
//	private int teamSize;
//	public Manager(String name,double salary,int teamSize) {
//		super(name,salary);
//		this.teamSize=teamSize;
//	}
//	@Override
//	public double calculateBonus() {
//		// TODO Auto-generated method stub
//		return super.calculateBonus();
//	}
//	
//}