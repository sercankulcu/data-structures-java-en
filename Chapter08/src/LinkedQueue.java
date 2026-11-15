import java.util.NoSuchElementException;

// Queue with a linked list: insert at the end (rear), remove at the head (front)
// Removing the head of a singly linked list is O(1); removing the tail would be O(n).
public class LinkedQueue {

	// Singly linked list node
	static class Node {
		int data;
		Node next;
		Node(int data) {
			this.data = data;
		}
	}

	private Node front, rear;    // front and rear nodes
	private int size;            // number of items

	public boolean isEmpty() {
		return size == 0;
	}

	public int size() {
		return size;
	}

	// Returns the front item without removing it
	public int first() {
		if (isEmpty())
			throw new NoSuchElementException();
		return front.data;
	}

	// Insert at the rear (enqueue), O(1)
	public void enqueue(int data) {
		Node temp = new Node(data);
		if (isEmpty()) {
			front = temp;            // the first node is both front and rear
		} else {
			rear.next = temp;        // the old rear is linked to the new node
		}
		rear = temp;
		size++;
	}

	// Remove the front item (dequeue), O(1)
	public int dequeue() {
		if (isEmpty())
			throw new NoSuchElementException();
		int result = front.data;
		front = front.next;
		if (front == null)
			rear = null;             // queue is now empty: rear must not point to the removed node
		size--;
		return result;
	}

	// Prints the items from front to rear
	public void printQueue() {
		System.out.print("Queue (front to rear):");
		for (Node node = front; node != null; node = node.next)
			System.out.print(" " + node.data);
		System.out.println("  size = " + size);
	}

	public static void main(String[] args) {
		LinkedQueue queue = new LinkedQueue();

		// Slide 22
		queue.enqueue(10);
		queue.enqueue(15);
		queue.enqueue(20);
		queue.printQueue();
		System.out.println("first() = " + queue.first());

		// Slide 23: they leave in the order 10, 15, 20 (FIFO)
		while (!queue.isEmpty())
			System.out.println("dequeue() -> " + queue.dequeue());
		System.out.println("front = " + queue.front + ", rear = " + queue.rear);

		// Removing from an empty queue: underflow
		try {
			queue.dequeue();
		} catch (NoSuchElementException e) {
			System.out.println("dequeue() on an empty queue: NoSuchElementException");
		}
	}
}

/* Expected output:
Queue (front to rear): 10 15 20  size = 3
first() = 10
dequeue() -> 10
dequeue() -> 15
dequeue() -> 20
front = null, rear = null
dequeue() on an empty queue: NoSuchElementException
*/
