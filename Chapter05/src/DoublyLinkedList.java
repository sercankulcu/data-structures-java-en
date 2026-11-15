// Doubly linked list: each node points to both the previous and the next node.
// Since head and tail are kept, insertion and removal at both ends are O(1).
public class DoublyLinkedList {

	// Node class - data, prev and next references
	static class Node {
		int data;
		Node prev;
		Node next;

		Node(int data) {
			this.data = data;
			this.prev = null;
			this.next = null;
		}
	}

	private Node head = null, tail = null;   // first and last node

	// Insert at the front - O(1)
	public void addFirst(int data) {
		Node newNode = new Node(data);
		if (head == null) {
			head = newNode;            // if the list is empty, the new node is both head and tail
			tail = newNode;
		} else {
			newNode.next = head;       // forward link
			head.prev = newNode;       // backward link
			head = newNode;
		}
	}

	// Insert at the end - the tail is known directly, no traversal: O(1)
	public void addLast(int data) {
		Node newNode = new Node(data);
		if (head == null) {
			head = newNode;
			tail = newNode;
		} else {
			newNode.prev = tail;       // backward link
			tail.next = newNode;       // forward link
			tail = newNode;
		}
	}

	// Insert at a given position (index starts at 0) - walking O(n), linking O(1)
	void addAt(int data, int index) {
		if (index == 0) { addFirst(data); return; }
		Node temp = head;
		for (int i = 0; i < index - 1 && temp != null; i++)
			temp = temp.next;
		if (temp == null || index < 0) { System.out.println("Invalid position."); return; }
		if (temp == tail) { addLast(data); return; }   // also updates tail
		Node newNode = new Node(data);
		newNode.next = temp.next;          // (1)
		newNode.prev = temp;               // (2)
		temp.next.prev = newNode;          // (3) must come before (4)
		temp.next = newNode;               // (4)
	}

	// Remove from the front - O(1)
	void removeFirst() {
		if (head == null) return;   // empty
		if (head == tail) {         // single node: head and tail both become null
			head = tail = null;
		} else {
			head = head.next;
			head.prev = null;       // no backward link to the removed node may remain
		}
	}

	// Remove from the end - one step with tail.prev: O(1)
	void removeLast() {
		if (tail == null) return;   // empty
		if (head == tail) {         // single node
			head = tail = null;
		} else {
			tail = tail.prev;
			tail.next = null;
		}
	}

	// Remove a given value - search O(n), relinking O(1)
	void remove(int data) {
		Node temp = head;
		while (temp != null && temp.data != data)
			temp = temp.next;
		if (temp == null) return;  // not found
		if (temp.prev != null)
			temp.prev.next = temp.next;
		else head = temp.next;     // removing the head
		if (temp.next != null)
			temp.next.prev = temp.prev;
		else tail = temp.prev;     // removing the tail
	}

	// Search - returns the element's index, or -1 if absent: O(n)
	int search(int target) {
		Node temp = head;
		int position = 0;
		while (temp != null) {
			if (temp.data == target)
				return position;
			position++;
			temp = temp.next;
		}
		return -1;
	}

	// Print forward - start at head and follow next: O(n)
	void printForward() {
		Node temp = head;
		System.out.print("Forward: ");
		while (temp != null) {
			System.out.print(temp.data + " <-> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	// Print backward - start at tail and follow prev: O(n)
	void printBackward() {
		Node temp = tail;
		System.out.print("Backward: ");
		while (temp != null) {
			System.out.print(temp.data + " <-> ");
			temp = temp.prev;
		}
		System.out.println("null");
	}

	public static void main(String[] args) {

		DoublyLinkedList list = new DoublyLinkedList();
		list.addLast(10);
		list.addLast(15);
		list.addLast(25);
		list.addFirst(1);
		list.printForward();    // Forward: 1 <-> 10 <-> 15 <-> 25 <-> null

		list.addLast(30);
		list.printForward();    // Forward: 1 <-> 10 <-> 15 <-> 25 <-> 30 <-> null
		list.printBackward();   // Backward: 30 <-> 25 <-> 15 <-> 10 <-> 1 <-> null

		list.removeLast();
		list.printForward();    // Forward: 1 <-> 10 <-> 15 <-> 25 <-> null

		list.addAt(12, 2);
		list.printForward();    // Forward: 1 <-> 10 <-> 12 <-> 15 <-> 25 <-> null
		System.out.println("search(15): " + list.search(15));  // 3

		list.remove(12);
		list.remove(15);
		list.printForward();    // Forward: 1 <-> 10 <-> 25 <-> null

		list.removeFirst();
		list.printForward();    // Forward: 10 <-> 25 <-> null

		list.remove(25);        // removing the tail: tail must be updated
		list.printBackward();   // Backward: 10 <-> null

		list.removeFirst();     // single node: head and tail become null
		list.printForward();    // Forward: null
		list.printBackward();   // Backward: null
	}
}

/* Expected output:
Forward: 1 <-> 10 <-> 15 <-> 25 <-> null
Forward: 1 <-> 10 <-> 15 <-> 25 <-> 30 <-> null
Backward: 30 <-> 25 <-> 15 <-> 10 <-> 1 <-> null
Forward: 1 <-> 10 <-> 15 <-> 25 <-> null
Forward: 1 <-> 10 <-> 12 <-> 15 <-> 25 <-> null
search(15): 3
Forward: 1 <-> 10 <-> 25 <-> null
Forward: 10 <-> 25 <-> null
Backward: 10 <-> null
Forward: null
Backward: null
*/
