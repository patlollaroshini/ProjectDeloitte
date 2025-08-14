package com.dev.inheritance;

public class TestBankApplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SavingsAccount sAccount =new SavingsAccount("SA1001",1000.0,5.0);
		
		sAccount.deposit(500.0);
		System.out.println("This balance in the amount is :"+ sAccount.getBalance());
		sAccount.addInterest();
		System.out.println( "The balance in the account after the interest is added:" +sAccount.getBalance());
        sAccount.withDraw(500);
		System.out.println( "The balance in the account after withdraw:" +sAccount.getBalance());

		
		
		OverDraftAccount odAccount = new OverDraftAccount("OD20003",20000.0,10000);
		System.out.println("The over draft allowed is :" +odAccount.getoverDraftLimit());
		odAccount.withDraw(25000.0);
		
		System.out.println("The available balance is:" + odAccount.getBalance());
          //upcasting
          Account odAccount1 = new OverDraftAccount("OD20005",10000.0,10000.0);	
	      odAccount1.withDraw(500.0);
	      SeniorCitizenSavingsAccount scAccount = new SeniorCitizenSavingsAccount("sc30004",30000.0,5.0,2.0);
	      scAccount.scInterest();
	      System.out.println(scAccount.getBalance());      
	}
}

