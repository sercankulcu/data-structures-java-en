// Singly linked list: head and tail references, a size field and the operations
// from the slides (insertion, removal, search, reversal, middle element, copying,
// removing duplicates, merging sorted lists, sorting).
public class SinglyLinkedList {

	// Node class - each node holds a value and a reference to the next node.
	static class Node {
		int data;        // the value stored in the node
		Node next;       // reference to the next node (null in the last node)

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	private Node head = null, tail = null;  // first and last node
	private int size = 0;                   // number of elements

	public int size() { return size; }                 // O(1)
	public boolean isEmpty() { return size == 0; }     // O(1)
	public Integer first() { return isEmpty() ? null : head.data; }  // null on an empty list

	// Insert at the front - O(1)
	void addFirst(int data) {
		Node newNode = new Node(data);
		newNode.next = head;       // first the new node must point to the old head
		head = newNode;            // then head moves to the new node
		if (tail == null) tail = newNode;  // if the list was empty, the new node is also the tail
		size++;
	}

	// Insert at the end - no traversal thanks to the tail reference: O(1)
	void addLast(int data) {
		Node newNode = new Node(data);
		if (head == null) {
			head = tail = newNode;      // a single node is both head and tail
		} else {
			tail.next = newNode;        // the old tail points to the new node
			tail = newNode;             // the new node is now the tail
		}
		size++;
	}

	// Insert at a given position (index starts at 0) - O(index)
	void addAt(int data, int index) {
		if (index == 0) { addFirst(data); return; }
		Node temp = head;
		for (int i = 0; i < index - 1 && temp != null; i++)
			temp = temp.next;
		if (temp == null || index < 0) {   // list shorter than index, or index negative
			System.out.println("Position not found.");
			return;
		}
		Node newNode = new Node(data);
		newNode.next = temp.next;   // (1) first set the new node's link
		temp.next = newNode;        // (2) then link the previous node to the new node
		if (temp == tail) tail = newNode;   // inserted at the end: update the tail
		size++;
	}

	// Remove from the front - returns the removed node, null on an empty list: O(1)
	Node removeFirst() {
		if (head == null)
			return null;
		Node temp = head;          // keep the node being removed
		head = head.next;
		temp.next = null;          // detach the removed node from the list completely
		if (head == null) tail = null;  // if the list became empty, tail is null too
		size--;
		return temp;
	}

	// Remove from the end - the second-to-last node must be found: O(n)
	void removeLast() {
		if (head == null) return;
		if (head.next == null) {   // single node
			head = tail = null;
			size--;
			return;
		}
		Node temp = head;
		while (temp.next.next != null)
			temp = temp.next;
		temp.next = null;
		tail = temp;               // the tail reference moves back
		size--;
	}

	// Remove a given value - search O(n) + relinking O(1)
	void remove(int key) {
		if (head == null) return;
		if (head.data == key) {
			head = head.next;
			if (head == null) tail = null;
			size--;
			return;
		}
		Node prev = head;
		Node temp = head.next;
		while (temp != null) {
			if (temp.data == key) {
				prev.next = temp.next;           // skip the node being removed
				if (temp == tail) tail = prev;   // removing the tail: update the tail
				size--;
				return;
			}
			prev = temp;
			temp = temp.next;
		}
		System.out.println("Not found.");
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
		return -1;   // not found
	}

	boolean contains(int v) { return search(v) != -1; }

	// Length - counts by traversing: O(n) (size() is O(1))
	int listLength() {
		int length = 0;
		Node temp = head;
		while (temp != null) {
			length++;
			temp = temp.next;
		}
		return length;
	}

	// Traverse and print - O(n)
	void printList() {
		Node temp = head;   // head stays put, only temp moves
		System.out.print("Linked List: ");
		while (temp != null) {
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println("null");
	}

	// Reverse - O(n) time, O(1) extra memory
	void reverse() {
		tail = head;                 // the old head becomes the new tail
		Node prev = null;
		Node current = head;
		Node next = null;
		while (current != null) {
			next = current.next;     // 1) save the successor
			current.next = prev;     // 2) reverse the link
			prev = current;          // 3) prev advances
			current = next;          // 4) current advances
		}
		head = prev;
	}

	// Middle element - slow and fast pointers, a single pass: O(n)
	// For an even length the second middle is returned.
	int findMiddle() {
		if (head == null)
			throw new IllegalStateException("List is empty");
		Node slow = head, fast = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;          // 1 step
			fast = fast.next.next;     // 2 steps
		}
		return slow.data;
	}

	// Deep copy - new nodes are created; O(n) with the tail reference
	SinglyLinkedList copy() {
		SinglyLinkedList newList = new SinglyLinkedList();
		Node temp = head;
		while (temp != null) {
			newList.addLast(temp.data);
			temp = temp.next;
		}
		return newList;
	}

	// Remove duplicates - the values seen so far go into a second list: O(n^2)
	void removeDuplicates() {
		SinglyLinkedList seen = new SinglyLinkedList();
		Node prev = null, temp = head;
		while (temp != null) {
			int v = temp.data;
			if (seen.contains(v)) {
				// The first node is never a duplicate, so prev is not null here.
				prev.next = temp.next;   // skip
				if (temp == tail) tail = prev;
				size--;
			} else {
				seen.addFirst(v);
				prev = temp;
			}
			temp = temp.next;
		}
	}

	// Merge two sorted lists - O(n + m) with the tail reference
	static SinglyLinkedList merge(SinglyLinkedList l1, SinglyLinkedList l2) {
		SinglyLinkedList result = new SinglyLinkedList();
		Node p1 = l1.head, p2 = l2.head;
		while (p1 != null && p2 != null) {
			if (p1.data <= p2.data) {   // on a tie l1 comes first
				result.addLast(p1.data);
				p1 = p1.next;
			} else {
				result.addLast(p2.data);
				p2 = p2.next;
			}
		}
		// append the remaining elements
		while (p1 != null) {
			result.addLast(p1.data);
			p1 = p1.next;
		}
		while (p2 != null) {
			result.addLast(p2.data);
			p2 = p2.next;
		}
		return result;
	}

	// Sort - swaps values, the nodes stay in place: O(n^2)
	void sort() {
		Node current = head;
		while (current != null) {
			Node other = current.next;
			while (other != null) {
				if (current.data > other.data) {
					int temp = current.data;
					current.data = other.data;
					other.data = temp;
				}
				other = other.next;
			}
			current = current.next;
		}
	}

	// Builds a list by appending the given values (helper for main)
	static SinglyLinkedList of(int... values) {
		SinglyLinkedList list = new SinglyLinkedList();
		for (int v : values)
			list.addLast(v);
		return list;
	}

	public static void main(String[] args) {

		// Creating and linking nodes by hand
		Node first = new Node(10);
		Node second = new Node(1);
		Node third = new Node(8);
		Node fourth = new Node(11);
		first.next = second;
		second.next = third;
		third.next = fourth;
		System.out.print("Built by hand: ");
		for (Node d = first; d != null; d = d.next)
			System.out.print(d.data + " -> ");
		System.out.println("null");             // 10 -> 1 -> 8 -> 11 -> null

		// Insert at the front
		SinglyLinkedList list = new SinglyLinkedList();
		list.addFirst(11);
		list.addFirst(8);
		list.addFirst(1);
		list.printList();                       // 1 -> 8 -> 11 -> null

		// Insert at the end, length and search
		list = of(10, 1, 8, 11);
		list.printList();                       // 10 -> 1 -> 8 -> 11 -> null
		System.out.println("listLength(): " + list.listLength() + ", size(): " + list.size()); // 4, 4
		System.out.println("search(8): " + list.search(8));     // 2
		System.out.println("search(99): " + list.search(99));   // -1

		// Insert at a position and remove a given value
		list.addAt(5, 2);
		list.printList();                       // 10 -> 1 -> 5 -> 8 -> 11 -> null
		list.remove(5);
		list.remove(8);
		list.printList();                       // 10 -> 1 -> 11 -> null

		// Remove from the front (three times), then on an empty list
		while (!list.isEmpty())
			System.out.println("removeFirst(): " + list.removeFirst().data); // 10, 1, 11
		System.out.println("removeFirst() on an empty list: " + list.removeFirst()); // null

		// Remove from the end
		list = of(10, 1, 8, 11);
		list.removeLast();
		list.addLast(5);                        // was the tail updated correctly?
		list.printList();                       // 10 -> 1 -> 8 -> 5 -> null

		// Reverse
		list = of(10, 8, 1, 11);
		list.reverse();
		list.printList();                       // 11 -> 1 -> 8 -> 10 -> null

		// Middle element
		System.out.println("Middle (10 8 1 11 5): " + of(10, 8, 1, 11, 5).findMiddle()); // 1
		System.out.println("Middle (10 8 1 11): " + of(10, 8, 1, 11).findMiddle());      // 1

		// Copying: changing the copy leaves the original unchanged
		list = of(10, 1, 8);
		SinglyLinkedList newList = list.copy();
		newList.addLast(99);
		list.printList();                       // 10 -> 1 -> 8 -> null
		newList.printList();                    // 10 -> 1 -> 8 -> 99 -> null

		// Remove duplicates
		list = of(3, 5, 3, 7, 5);
		list.removeDuplicates();
		list.printList();                       // 3 -> 5 -> 7 -> null

		// Merge sorted lists
		merge(of(1, 4, 7), of(2, 3, 8)).printList(); // 1 -> 2 -> 3 -> 4 -> 7 -> 8 -> null

		// Sort
		list = of(4, 1, 3, 2);
		list.sort();
		list.printList();                       // 1 -> 2 -> 3 -> 4 -> null
	}
}

/* Expected output:
Built by hand: 10 -> 1 -> 8 -> 11 -> null
Linked List: 1 -> 8 -> 11 -> null
Linked List: 10 -> 1 -> 8 -> 11 -> null
listLength(): 4, size(): 4
search(8): 2
search(99): -1
Linked List: 10 -> 1 -> 5 -> 8 -> 11 -> null
Linked List: 10 -> 1 -> 11 -> null
removeFirst(): 10
removeFirst(): 1
removeFirst(): 11
removeFirst() on an empty list: null
Linked List: 10 -> 1 -> 8 -> 5 -> null
Linked List: 11 -> 1 -> 8 -> 10 -> null
Middle (10 8 1 11 5): 1
Middle (10 8 1 11): 1
Linked List: 10 -> 1 -> 8 -> null
Linked List: 10 -> 1 -> 8 -> 99 -> null
Linked List: 3 -> 5 -> 7 -> null
Linked List: 1 -> 2 -> 3 -> 4 -> 7 -> 8 -> null
Linked List: 1 -> 2 -> 3 -> 4 -> null
*/
