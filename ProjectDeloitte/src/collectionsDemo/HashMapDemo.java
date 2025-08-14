package collectionsDemo;

import java.util.HashMap;
import java.util.Map.Entry;

public class HashMapDemo {
	
	//order of insertion is maintains
	//ordered is key
	// insertion and deletions are slow
	//extractions is faster
	 // Unordered, no guarantee of insertion order
    // Allows one null key and multiple null values
    // Not thread-safe

	public static void main(String[] args) {

			HashMap<String,Integer> marks = new HashMap<>();
			
			marks.put("Math", 78);
			marks.put("Computers", 98);
			marks.put("English", 99);
			marks.put("Science", 69);
			marks.put("Social", 58);

			System.out.println(marks);
			
			System.out.println(marks.get("Science"));

	        for(Entry<String,Integer> mark: marks.entrySet()) {
	        	System.out.println(mark.getKey() + ":" + mark.getValue());
	        }
	}

}
