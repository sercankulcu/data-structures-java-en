// Circular linked list: the last node points to the first node instead of null.
// Only the tail is kept; head = tail.next.
public class CircularLinkedList {

	// Node class
	static class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	private Node tail;   // head = tail.next
	private int size;    // number of elements

	int size() { return size; }

	// Insert at the end - O(1)
	void addLast(int value) {
		Node temp = new Node(value);
		if (tail == null) {
			tail = temp;
			tail.next = tail;             // a single node points to itself
		} else {
			temp.next = tail.next;        // the new node points to the head
			tail.next = temp;             // the old tail points to the new node
			tail = temp;                  // the new node is now the tail
		}
		size++;
	}

	// Insert at the front - addLast without the line tail = temp: O(1)
	void addFirst(int value) {
		Node temp = new Node(value);
		if (tail == null) {
			tail = temp;
			tail.next = tail;
		} else {
			temp.next = tail.next;
			tail.next = temp;
		}   // tail is unchanged
		size++;
	}

	// Remove from the front - O(1)
	void removeFirst() {
		if (tail == null) return;
		Node head = tail.next;
		if (head == tail)   // single node
			tail = null;
		else
			tail.next = head.next;
		size--;
	}

	// Remove from the end - traverse to find the second-to-last node: O(n)
	void removeLast() {
		if (tail == null) return;
		if (tail.next == tail) tail = null;   // single node
		else {
			Node temp = tail.next;
			while (temp.next != tail)         // second to last
				temp = temp.next;
			temp.next = tail.next;            // link to the head
			tail = temp;
		}
		size--;
	}

	// Rotate - the old head moves to the back, no link changes: O(1)
	void rotate() {
		if (tail != null)
			tail = tail.next;
	}

	// Print - a ring has no null, so the condition is != tail: O(n)
	void print() {
		System.out.print("Circular List: ");
		if (tail == null) { System.out.println("(empty)"); return; }
		Node current = tail.next;
		while (current != tail) {
			System.out.print(current.data + " -> ");
			current = current.next;
		}
		System.out.println(current.data + " -> (" + tail.next.data + ")");  // the last node is printed separately
	}

	public static void main(String[] args) {

		CircularLinkedList list = new CircularLinkedList();
		list.addLast(1);
		list.addLast(8);
		list.addLast(10);
		list.print();      // Circular List: 1 -> 8 -> 10 -> (1)

		list.addFirst(5);
		list.print();      // Circular List: 5 -> 1 -> 8 -> 10 -> (5)

		list.removeFirst();
		list.print();      // Circular List: 1 -> 8 -> 10 -> (1)

		list.addLast(16);
		list.print();      // Circular List: 1 -> 8 -> 10 -> 16 -> (1)
		list.removeLast();
		list.print();      // Circular List: 1 -> 8 -> 10 -> (1)
		System.out.println("size: " + list.size());   // 3

		// Round-robin: serve the front element each round, then rotate
		System.out.print("Round-robin: ");
		for (int round = 1; round <= 4; round++) {
			System.out.print(list.tail.next.data + " ");
			list.rotate();
		}
		System.out.println();   // 1 8 10 1

		// A single-node list and an empty list
		CircularLinkedList single = new CircularLinkedList();
		single.addLast(7);
		single.print();    // Circular List: 7 -> (7)
		single.removeLast();
		single.print();    // Circular List: (empty)
	}
}

/* Expected output:
Circular List: 1 -> 8 -> 10 -> (1)
Circular List: 5 -> 1 -> 8 -> 10 -> (5)
Circular List: 1 -> 8 -> 10 -> (1)
Circular List: 1 -> 8 -> 10 -> 16 -> (1)
Circular List: 1 -> 8 -> 10 -> (1)
size: 3
Round-robin: 1 8 10 1
Circular List: 7 -> (7)
Circular List: (empty)
*/
