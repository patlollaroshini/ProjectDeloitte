package com.dev.work;

public class BankAccount {
	
	String accountHolder;
	double balance;

	BankAccount(){
		this.accountHolder="Unknown";
		this.balance=0.0;
		
	}
	
	BankAccount(String name){
		this.accountHolder=name;
		this.balance=0.0;
	}
	BankAccount(String name,double initialDeposit){
		this.accountHolder=name;
		this.balance= initialDeposit;
	}
	
	void displayDetails() {
		System.out.println("Account Holder: "+ accountHolder);
		System.out.println("Balance:" + balance);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount("roshini");
        BankAccount acc3 = new BankAccount("reddy",5000.0);

        acc1.displayDetails();
        System.out.println();
        
        acc2.displayDetails();
        System.out.println();
        
        acc3.displayDetails();
        System.out.println();
        
        
	}

}
