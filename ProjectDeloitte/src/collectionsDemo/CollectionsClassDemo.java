package collectionsDemo;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsClassDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> alInt = new ArrayList<>();

		alInt.add(12);
		alInt.add(122);
		alInt.add(123);
		alInt.add(124);
		alInt.add(125);

		alInt.add(712);
		alInt.add(1322);
		alInt.add(453);
		alInt.add(94);
		alInt.add(8125);

		System.out.println(alInt);
		Collections.sort(alInt);
		System.out.println(alInt);
		Collections.reverse(alInt);
		System.out.println(alInt);

		Collections.shuffle(alInt);
		System.out.println(alInt);

		int max1 = Collections.max(alInt);
		System.out.println(max1);
		int min1 = Collections.min(alInt);
		System.out.println(min1);

		Collections.fill(alInt, 5);
		System.out.println(alInt);

	}

}
