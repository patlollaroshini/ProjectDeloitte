package com.dev.inheritance;

public class SeniorCitizenSavingsAccount extends SavingsAccount {
	
	
   private double additionInterest;
	
	

	public SeniorCitizenSavingsAccount(String accountNumber, double balance, double interestRate,double additionInterest) {
		super(accountNumber, balance, interestRate);
	   this.additionInterest=additionInterest;	
		// TODO Auto-generated constructor stub
	}
     
	public void scInterest() {
		double interest =getBalance() * additionInterest / 100;
		deposit(interest);
	}
	
}



