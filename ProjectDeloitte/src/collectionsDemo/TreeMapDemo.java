package collectionsDemo;

import java.util.TreeMap;
import java.util.Map.Entry;

public class TreeMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    TreeMap<String,Integer> marks = new TreeMap<>();
    
    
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
};
