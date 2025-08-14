package com.dev.interfaces;

public class HDFCBank implements Bank{

	//int minBalance=2000;

	@Override
	public void credit() {
		// TODO Auto-generated method stub
		System.out.println("HDFC-Credit Method");
		
	} 

	@Override
	public void debit() {
		// TODO Auto-generated method stub
		System.out.println("HDFC-Debit Method");

	}

	@Override
	public void calcInterest() {
		// TODO Auto-generated method stub
		System.out.println("HDFC-Calculate Interest 2%");
	}

	public void fundTxnNEFT() {
		System.out.println("HDFC-Fund Transfer using NEFT");
		
	}
	
	public void payUtilityBill() {
		System.out.println("HDFC-Pay Utiltiy Bill");
	}
	
	public void checkMinBalance() {
		System.out.println("The minimum Balance is:" + minBalance);
	}
	 
	public void guidelines() {
		System.out.println("HDFC-overridden ");
	}
	
	public void fiGuidelines() {
		System.out.println("overriden");
	}
	
}

