package com.dev.interfaces;

public class TestBankApplication {
	
	

	public static void main(String[] args) {
     
		HDFCBank hdfc1=new HDFCBank();
		hdfc1.credit();
		hdfc1.debit();
		hdfc1.calcInterest();
		hdfc1.checkMinBalance();
		Bank.DefaultMethodDemo();
		Bank.staticMethodDemo();
		hdfc1.guidelines();
		hdfc1.fiGuidelines();
		
		//upcasting
		Bank hdfc2=new HDFCBank();
		hdfc2.credit();
		hdfc2.debit();
		hdfc2.calcInterest();
		
////	   RBI hdfc3= new HDFCBank();
//	   hdfc3.guidelines();
//	   hdfc3.fiGuidelines();
	   
//	   
//	   FinancialInsitution hdfc4 = new HDFCBank();
//	   hdfc4.fiGuidelines();
	}

}
