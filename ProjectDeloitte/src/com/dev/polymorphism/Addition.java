//package com.dev.polymorphism;
//
//public class Addition {
//	//non static overloading
//	
//	public int add(int x,int y) {
//		return x+y;
//	}
//	public double add(int x,double y) {
//		return x+y;
//	}
//	public double add(double x,int y) {
//		return x+y;
//	}
//	
//	public int add(int x,int y,int z) {
//		return x+y;
//	}
//	
//	public String add(int x,String y) {
//		return x+y;
//	}
//	
//	public String  add(String x,int y) {
//		return x+y;
//	}
//
//	
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//        Addition addition= new Addition();
//        System.out.println(addition.add(10,20.45));
//        System.out.println (addition.add(10, 20));
//        System.out.println(addition.add("hello", 10));
//        
//        
//	}
//
//}

package com.dev.polymorphism;

public class Addition {

    // Overloaded static methods
    public static int add(int x, int y) {
        return x + y;
    }

    public static double add(int x, double y) {
        return x + y;
    }

    public static double add(double x, int y) {
        return x + y;
    }

    public static int add(int x, int y, int z) {
        return x + y + z;
    }

    public static String add(int x, String y) {
        return x + y;
    }

    public static String add(String x, int y) {
        return x + y;
    }

    // Main method to test overloaded methods
    public static void main(String[] args) {
        System.out.println(add(10, 20));          // int + int = 30
        System.out.println(add(10, 20.45));       // int + double = 30.45
        System.out.println(add(20.45, 10));       // double + int = 30.45
        System.out.println(add(10, 20, 30));      // int + int + int = 60
        System.out.println(add(10, " bonus"));    // int + String = "10 bonus"
        System.out.println(add("bonus ", 10));    // String + int = "bonus 10"
    }
}
