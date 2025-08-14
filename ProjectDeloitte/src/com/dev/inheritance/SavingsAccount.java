package com.dev.inheritance;

public class SavingsAccount extends Account{
	private double interestRate;
  
	public SavingsAccount(String accountNumber, double balance,double interestRate) {
		super(accountNumber, balance);
		this.interestRate= interestRate;
		// TODO Auto-generated constructor stub
	}

     
	public double getinterestRate() {
		return interestRate;
	}
	
	public void addInterest() {
		double interest=getBalance() * interestRate/100;
		deposit(interest);
	}
	
}

