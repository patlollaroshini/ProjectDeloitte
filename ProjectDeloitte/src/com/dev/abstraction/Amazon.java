//package com.dev.abstraction;
//
//public abstract class Amazon {
// private double amazonDiscount;
// 
// //no arg constructor
// public Amazon() {
//	 amazonDiscount=0.02;
//	 
// }
// public double getAmazonDiscount() {
//	 return amazonDiscount;
// }
// 
// abstract void sellProduct(double price);
// 
// 
//}
//
//class AmazonSeller extends Amazon{
//  
//	private double sellerDiscount;
////	private double primeDiscount;
//	
//	public AmazonSeller(double sellerDiscount,double primeDiscount) {
//		this.sellerDiscount=sellerDiscount;
////		this.primeDiscount=primeDiscount;
//	}
//	
//	@Override
//	void sellProduct(double price) {
//		// TODO Auto-generated method stub
//		double amount=price-(price*getAmazonDiscount()+ sellerDiscount);
//		System.out.println("Amount to be paid after seller discount:" + amount);
//	}
//	
//	
//}


package com.dev.abstraction;

public abstract class Amazon {
    private double amazonDiscount;

    // No-arg constructor
    public Amazon() {
        amazonDiscount = 0.02; // 2% Amazon discount
    }

    public double getAmazonDiscount() {
        return amazonDiscount;
    }

    // Abstract method
    abstract void sellProduct(double price);
}
