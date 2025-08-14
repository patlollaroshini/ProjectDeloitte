package com.dev.modifiers;


public class NestedClassDemo {
	String msg= "I am nested class demo";
	
	public class InnerClass{
		public void print() {
			System.out.println("i am inner class");
			System.out.println("The nested class message is:" + msg);
		}
	}
    public static class StaticInnerClass{
    	public void print() {
			System.out.println("i am static inner class");
			//System.out.println("The nested class message is" + msg); // msg is no static variable
		}
    }
	
	public static void main(String[] args) {
      NestedClassDemo outer = new NestedClassDemo();
      System.out.println(outer.msg);
      
      NestedClassDemo.InnerClass obj = outer.new InnerClass();
      obj.print();
      
      NestedClassDemo.StaticInnerClass staticNested = new NestedClassDemo.StaticInnerClass();
      staticNested.print();
	}
	

}
