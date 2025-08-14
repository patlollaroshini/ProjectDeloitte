package collectionsDemo;
import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityDequeDemo {

	public static void main(String[] args) {
//		PriorityQueue<Object> pq = new PriorityQueue<>();
		PriorityQueue<Integer> pq = new PriorityQueue<>();

		pq.add(1);
		pq.add(2);
		pq.add(3);
		pq.add(4);
		//pq.add("roshin");
		
		System.out.println(pq);
		
		pq.peek();
		System.out.println("Poll: " + pq.poll());
        System.out.println("After poll: " + pq);

        boolean contains300 = pq.contains(300);
        System.out.println(contains300);

        pq.add(500);
        pq.add(50);
        System.out.println( pq);

        System.out.println(pq.size());
        
        pq.offer(1005);
        System.out.println( pq);

        Iterator<Integer> iterator = pq.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        pq.clear();
        System.out.println( pq);
	}

}
