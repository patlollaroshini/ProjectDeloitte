package com.dev.inheritance;

public class OverDraftAccount extends Account {
	

	 private double overDraftLimit;
 public OverDraftAccount(String accountNumber, double balance,double overDraftLimit) {
		super(accountNumber, balance);
		this.overDraftLimit=overDraftLimit;
		// TODO Auto-generated constructor stub
	}
 public double getoverDraftLimit() {
	 return overDraftLimit;
	 
 }
 @Override
 public void withDraw(double amount) {
	 if(amount>0 && amount <= getBalance()+overDraftLimit) {
		 super.withDraw(amount);
	 }

 }
 
 
 
}
