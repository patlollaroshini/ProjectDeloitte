package collectionsDemo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;

public class GenericBoundDemo {

	// ? - wild card character - unbound wild card
	// it is used to accept any type of an object

	// lower bound restriction : ? super Field (field represents super class)

	// upper bound restriction : ? extends field (field represents sub class)

	public static void sample(Collection<? super Integer> collection) {

		// parse all integers and number (number is a super class to integer)

	}

	public static void sample1(Collection<? extends Number> collection) {

//type should be the extended class to number 
	}
	
	
	public static void studentMethod(Collection<? extends Student> collection) {
		
	}

	public static void main(String[] args) {

		sample(new ArrayList<Integer>());
		// sample(new ArrayList<Double>());
		// sample(new ArrayList<String>());
		sample(new ArrayList<Number>());
		sample(new ArrayList<Object>());
		
		sample1(new LinkedList<Integer>());
		sample1(new LinkedList<Double>());
		sample1(new LinkedList<Byte>());
		sample1(new LinkedList<Short>());
		//sample1(new LinkedList<Boolean>());
		
		//sample1(new LinkedList<String>());
         //sample1(new LinkedList<Object>());
		
		studentMethod(new LinkedList<Student>());
		
		studentMethod(new LinkedList<Dept>()); //Dept extends student because subclass
	
		//studentMethod(new LinkedList<String>());


	}

}
