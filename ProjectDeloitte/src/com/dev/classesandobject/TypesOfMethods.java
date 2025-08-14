//package com.dev.classesandobject;
//
//public class TypesOfMethods {
//	
//// A method with aruguments and return type
//	public static int method1(int x,int y) {
//		return x+y;
//	}
////A method without args and no return type
//	public static void method2() {
//		int x=10;
//		int y=20;
//		System.out.println("method2:" + (x+y));
//	}
////method with args and no return type
//	
//	public static void method3(int a, int b) {
//		System.out.println("Sum in method3: " + (a + b));
//	}
//
//	
////method without args and return type
//	
//	public static String method4() {
////		int x = 5;
////		int y = 15;
//		return "hello";
//	}
//
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//       method1(10,20);
//       method2();
//       method3(30,50);
//       String method4=method4();
//      System.out.println("output of method4:" + method4);
//	}
//
//}


//non Static

package com.dev.classesandobject;

public class TypesOfMethods {
    
    // A method with arguments and return type
    public int method1(int x, int y) {
        return x + y;
    }

    // A method without arguments and no return type
    public void method2() {
        int x = 10;
        int y = 20;
        System.out.println("method2: " + (x + y));
    }

    // A method with arguments and no return type
    public void method3(int a, int b) {
        System.out.println("Sum in method3: " + (a + b));
    }

    // A method without arguments and with return type
    public String method4() {
        return "hello";
    }

    public static void main(String[] args) {
        // Creating object since methods are non-static
        TypesOfMethods obj = new TypesOfMethods();

        int result1 = obj.method1(10, 20);
        System.out.println("Result of method1: " + result1);

        obj.method2();

        obj.method3(30, 50);

        String result4 = obj.method4();
        System.out.println("Output of method4: " + result4);
    }
}

