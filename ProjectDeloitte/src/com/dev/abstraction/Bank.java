package com.dev.abstraction;

abstract class Account{
	//static,final,etc....
	static final long accNum=1234567890;
	String accType="Savings";
	//public abstract int var=10;
	
	public Account() {
		System.out.println("Constructor for account class");
	}
	
	
	//abstract method
	public abstract void transaction();
	
	//non abstract static method-preventing it from overriridng
	public final void getIfscCode() {
		System.out.println("Bank1002122");
	}
	
//	public static void bankPolicy() {
//        System.out.println("All accounts must maintain a minimum balance of ₹1000.");
//    }
}

public class Bank extends Account{
	
    @Override
	public void transaction() {
        System.out.println("Fund Transaction");   
    	
} 
    
    public void getIfscCode1() {
    	System.out.println("IFSC1002122");
    }
    public static void main(String[] args) {
    	
    	//Account.bankPolicy();
    	Bank bank = new Bank();
//    	System.out.println(bank.accNum);
    	System.out.println(bank.accType);
    	bank.getIfscCode(); //bank implem
    	bank.transaction();
    	
    	bank.getIfscCode1();
    	//Account obj= new Account();
    	
    	//upcasting 
    	Account obj = new Bank();
    	obj.getIfscCode(); //account
    	obj.transaction();
    }
}