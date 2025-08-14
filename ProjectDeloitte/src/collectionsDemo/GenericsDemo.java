package collectionsDemo;
;

class GenericClass<T>{
	public void display(T a,T b) {
		System.out.println("The output is:" + a+b);
		
	}
	
}

interface GenericInterface<T>{
	T concat(T a,T b);
}

class TestGenericInterfaceInt implements GenericInterface<Integer>{
	public Integer concat(Integer a ,Integer b) {
		return a+b;
	}
}

class TestGenericInterfaceStr implements GenericInterface<String>{
	public String concat(String a,String b) {
		return a+b;
	}
}


public class GenericsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          GenericClass<Integer>obj = new GenericClass<>();
          obj.display(20, 10);
          
          GenericClass<String>obj1 = new GenericClass<>();
          obj1.display("Smith", "Kim");
          
          
          TestGenericInterfaceInt obj2 = new TestGenericInterfaceInt();
          Integer concat = obj2.concat(10,20);
          System.out.println(concat);
          
          TestGenericInterfaceInt obj3= new TestGenericInterfaceInt();
         // System.out.println(obj3.concat("Kim","Smith"));
          
          Employee emp1 = new Employee(111,"Kim Smith",45,4500000.00);
          Employee emp2 = new Employee(222,"Roshini",45,2457790.00);
          
          
          
	}

}
