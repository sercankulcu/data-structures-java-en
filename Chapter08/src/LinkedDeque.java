// Double-ended queue (deque) with a doubly linked list
// Insertion and removal at both ends are O(1). Removing from an empty deque returns null.
public class LinkedDeque<E> {

	// Doubly linked list node
	static class Node<E> {
		E data;
		Node<E> prev, next;
		Node(E data) { this.data = data; }
	}

	private Node<E> head, tail;   // front and rear ends
	private int size = 0;

	public boolean isEmpty() { return size == 0; }
	public int size()        { return size; }
	public E first()         { return isEmpty() ? null : head.data; }
	public E last()          { return isEmpty() ? null : tail.data; }

	public void addFirst(E data) {
		Node<E> node = new Node<>(data);
		if (isEmpty()) {
			head = tail = node;
		} else {
			node.next = head;
			head.prev = node;
			head = node;
		}
		size++;
	}

	// Mirror image of addFirst: head <-> tail, prev <-> next
	public void addLast(E data) {
		Node<E> node = new Node<>(data);
		if (isEmpty()) {
			head = tail = node;
		} else {
			node.prev = tail;
			tail.next = node;
			tail = node;
		}
		size++;
	}

	public E removeFirst() {
		if (isEmpty()) return null;
		E data = head.data;
		head = head.next;
		if (head == null)
			tail = null;       // now empty
		else
			head.prev = null;
		size--;
		return data;
	}

	public E removeLast() {
		if (isEmpty()) return null;
		E data = tail.data;
		tail = tail.prev;      // thanks to prev, no need to search for the second-to-last node
		if (tail == null)
			head = null;       // now empty
		else
			tail.next = null;
		size--;
		return data;
	}

	// Prints the items from head to tail
	public void display() {
		System.out.print("Deque (head -> tail):");
		for (Node<E> node = head; node != null; node = node.next)
			System.out.print(" " + node.data);
		System.out.println("  size = " + size);
	}

	public static void main(String[] args) {
		// Slide 32
		LinkedDeque<Integer> deque = new LinkedDeque<>();
		deque.addLast(5);
		deque.addLast(8);
		deque.addFirst(3);
		deque.addLast(9);
		deque.display();                                                 // 3 5 8 9
		System.out.println("first() = " + deque.first() + ", last() = " + deque.last());
		System.out.println("removeLast() -> " + deque.removeLast());     // 9
		System.out.println("removeFirst() -> " + deque.removeFirst());   // 3
		deque.display();                                                 // 5 8

		// Slide 36: when the last item leaves, both ends must be null
		System.out.println("removeLast() -> " + deque.removeLast());     // 8
		System.out.println("removeLast() -> " + deque.removeLast());     // 5
		System.out.println("Empty? " + deque.isEmpty() + ", first() = " + deque.first() + ", last() = " + deque.last());
		System.out.println("removeFirst() on an empty deque -> " + deque.removeFirst());
	}
}

/* Expected output:
Deque (head -> tail): 3 5 8 9  size = 4
first() = 3, last() = 9
removeLast() -> 9
removeFirst() -> 3
Deque (head -> tail): 5 8  size = 2
removeLast() -> 8
removeLast() -> 5
Empty? true, first() = null, last() = null
removeFirst() on an empty deque -> null
*/
