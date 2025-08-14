package collectionsDemo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	// ArrayList class has the array data structure implemented on the background
	// Accessing the data is much faster
	// Data aggregations or manipulate it is slower LinkedList

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// type safety
		//ArrayList<Integer> al = new ArrayList<>();
		
		//upcasting
		List<Integer>al= new ArrayList<>();
		
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		System.out.println(al.size());

		
		
		al.add(100);
		al.add(200);
		al.add(300);
		al.add(400);
		al.add(500);

		System.out.println(al.size());
		ArrayList<Integer> al1 = new ArrayList<>();

		System.out.println(al.indexOf(100));

		System.out.println(al1.isEmpty());

		al.add(3, 1000);

		System.out.println(al.size());

		System.out.println(al);

		al1.add(12);
		al1.add(122);
		al1.add(123);
		al1.add(124);
		al1.add(125);
		al1.add(12);
		al1.add(122);
		al1.add(123);
		al1.add(124);
		System.out.println(al1);

		al.addAll(al1);
		System.out.println(al);
		
		

		System.out.println(al.size());

		al.remove(3);
		System.out.println(al);

		System.out.println("**************");

		for (int i = 0; i < al.size(); i++) {
			System.out.println(al.get(i));
		}

		System.out.println("**************");
		int j = 0;

		while (j < al.size()) {
			System.out.println(al.get(j));
			j++;
		}

		System.out.println("**************");
		// enhanced for loop
		for (Integer i : al) {
			System.out.println(i);

		}

		System.out.println("**************");

		// using iterator ->iterable interface

		Iterator<Integer> iterator = al.iterator();

		while (iterator.hasNext()) {
			System.out.println(iterator.next());

		}

		ArrayList<String> strList = new ArrayList<>();

		strList.add("rose");
		strList.add("jasmine");
		strList.add("white rose");
		strList.add("tulips");
		strList.add("sunflower");
		strList.add("lily");

		System.out.println(strList);

		strList.add(2, "lotus");
		System.out.println(strList);

		strList.remove(2);
		System.out.println(strList);

		for (String flowers : strList) {
			System.out.println(flowers);
		}

		System.out.println("********");

		int j1 = 0;
		while (j1 < strList.size()) {
			System.out.println(strList.get(j1));
			j1++;
		}

	}
}
