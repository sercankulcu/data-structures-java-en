import java.util.ArrayDeque;
import java.util.Deque;

// Application: a queue with two stacks
// inbox is for insertions, outbox for removals. When outbox runs empty, everything in inbox
// is moved over; the move reverses the order. Each item is moved at most once: dequeue is amortized O(1).
public class TwoStackQueue {

	Deque<Integer> inbox = new ArrayDeque<>();
	Deque<Integer> outbox = new ArrayDeque<>();

	void enqueue(int x) {
		inbox.push(x);
	}

	// On an empty queue outbox.pop() throws NoSuchElementException
	int dequeue() {
		if (outbox.isEmpty())
			while (!inbox.isEmpty())
				outbox.push(inbox.pop());
		return outbox.pop();
	}

	public static void main(String[] args) {
		// Slide 44
		TwoStackQueue q = new TwoStackQueue();
		q.enqueue(1);
		q.enqueue(2);
		q.enqueue(3);
		System.out.print("Order out: " + q.dequeue());   // move: 3, 2, 1 into outbox
		q.enqueue(4);
		System.out.print(" " + q.dequeue());
		System.out.print(" " + q.dequeue());
		System.out.println(" " + q.dequeue());         // 1 2 3 4 = the order in
	}
}

/* Expected output:
Order out: 1 2 3 4
*/
