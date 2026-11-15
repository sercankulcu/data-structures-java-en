import java.util.Comparator;
import java.util.PriorityQueue;

// Java's built-in PriorityQueue class: inside, it is an array-based binary min-heap
public class PriorityQueueExample {

	// Emergency room patient: the smaller priority goes first
	static class Patient {
		String name;
		int priority;

		Patient(String name, int priority) {
			this.name = name;
			this.priority = priority;
		}
	}

	public static void main(String[] args) {
		// Default: min-heap
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.offer(5);
		pq.offer(1);
		pq.offer(8);
		System.out.println(pq.peek()); // looks: 1, O(1)
		System.out.println(pq.poll()); // removes: 1, O(log n)
		System.out.println(pq.poll()); // 5
		System.out.println(pq.size()); // 1

		// A heap is not sorted; only the root is known
		PriorityQueue<Integer> q = new PriorityQueue<>();
		q.offer(3);
		q.offer(1);
		q.offer(2);
		System.out.println("3, 1, 2 added: " + q);

		// Reversed comparator for a max-heap
		PriorityQueue<Integer> maxPq = new PriorityQueue<>(Comparator.reverseOrder());
		maxPq.offer(5);
		maxPq.offer(1);
		maxPq.offer(8);
		System.out.println("maxPq.peek() = " + maxPq.peek());

		// Comparator for objects: the smaller priority goes first
		PriorityQueue<Patient> er = new PriorityQueue<>(Comparator.comparingInt(p -> p.priority));
		er.offer(new Patient("sprain", 4));
		er.offer(new Patient("heart attack", 1));
		er.offer(new Patient("fracture", 3));
		er.offer(new Patient("high fever", 2));
		while (!er.isEmpty()) {
			Patient p = er.poll();
			System.out.println("Next patient: (" + p.priority + ", " + p.name + ")");
		}
	}
}

/* Expected output:
1
1
5
1
3, 1, 2 added: [1, 3, 2]
maxPq.peek() = 8
Next patient: (1, heart attack)
Next patient: (2, high fever)
Next patient: (3, fracture)
Next patient: (4, sprain)
*/
