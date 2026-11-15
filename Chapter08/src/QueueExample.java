import java.util.ArrayDeque;
import java.util.Queue;

// The queue in the Java library: the Queue interface, implemented by ArrayDeque
// Our own classes use enqueue/dequeue; the library uses offer/poll/peek.
public class QueueExample {

	public static void main(String[] args) {
		// ArrayDeque is implemented with a circular array
		Queue<Integer> q = new ArrayDeque<>();

		// Insert at the rear (enqueue)
		q.offer(20);
		q.offer(10);
		q.offer(15);
		System.out.println("Queue (front to rear): " + q);   // [20, 10, 15]

		// Look at the front item without removing it (peek)
		System.out.println("peek() = " + q.peek());          // 20

		// Remove the front item (poll)
		System.out.println("poll() = " + q.poll() + " -> " + q);  // 20 -> [10, 15]
		System.out.println("poll() = " + q.poll() + " -> " + q);  // 10 -> [15]
		System.out.println("size() = " + q.size());          // 1
		System.out.println("poll() = " + q.poll() + " -> " + q);  // 15 -> []

		// On an empty queue poll/peek do not throw; they return null
		System.out.println("poll() = " + q.poll() + " (empty queue)");

		// remove(), however, throws an exception on an empty queue
		try {
			q.remove();
		} catch (java.util.NoSuchElementException e) {
			System.out.println("remove() on an empty queue: NoSuchElementException");
		}
	}
}

/* Expected output:
Queue (front to rear): [20, 10, 15]
peek() = 20
poll() = 20 -> [10, 15]
poll() = 10 -> [15]
size() = 1
poll() = 15 -> []
poll() = null (empty queue)
remove() on an empty queue: NoSuchElementException
*/
