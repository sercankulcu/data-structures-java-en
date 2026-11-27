// Doubly linked list with sentinel nodes: two fixed nodes that carry no data
// (header, trailer) sit at the two ends of the list. Every real node always has
// a predecessor and a successor, so no null checks are needed.
public class SentinelDoublyLinkedList {

	// Node class
	static class Node {
		int data;
		Node prev;
		Node next;

		Node(int data) {
			this.data = data;
		}
	}

	private final Node header = new Node(0);    // header sentinel (data unused)
	private final Node trailer = new Node(0);   // trailer sentinel (data unused)
	private int size = 0;

	SentinelDoublyLinkedList() {
		header.next = trailer;   // empty list: the two sentinels point to each other
		trailer.prev = header;
	}

	int size() { return size; }
	boolean isEmpty() { return size == 0; }

	// Insert between pred and succ - no if, four link assignments: O(1)
	Node addBetween(int v, Node pred, Node succ) {
		Node newNode = new Node(v);
		newNode.prev = pred;
		newNode.next = succ;
		pred.next = newNode;
		succ.prev = newNode;
		size++;
		return newNode;
	}

	Node addFirst(int v) { return addBetween(v, header, header.next); }
	Node addLast(int v) { return addBetween(v, trailer.prev, trailer); }

	// Remove a known node - the neighbors always exist, no head/tail update: O(1)
	int remove(Node d) {
		d.prev.next = d.next;
		d.next.prev = d.prev;
		size--;
		return d.data;
	}

	// Removing from the front and from the end also uses remove(d): O(1)
	Integer removeFirst() { return isEmpty() ? null : remove(header.next); }
	Integer removeLast() { return isEmpty() ? null : remove(trailer.prev); }

	// Traversal starts at header.next and stops at trailer
	void print() {
		System.out.print("Sentinel List: [header] <-> ");
		for (Node p = header.next; p != trailer; p = p.next)
			System.out.print(p.data + " <-> ");
		System.out.println("[trailer]  (size = " + size + ")");
	}

	public static void main(String[] args) {
		SentinelDoublyLinkedList list = new SentinelDoublyLinkedList();
		list.print();                    // [header] <-> [trailer]  (size = 0)

		Node front = list.addFirst(10);
		list.addFirst(5);
		list.print();                    // [header] <-> 5 <-> 10 <-> [trailer]  (size = 2)

		list.remove(front);              // the last real node is removed; no special case
		list.print();                    // [header] <-> 5 <-> [trailer]  (size = 1)

		list.addLast(20);
		list.addLast(30);
		list.print();                    // [header] <-> 5 <-> 20 <-> 30 <-> [trailer]  (size = 3)

		System.out.println("removeFirst(): " + list.removeFirst());   // 5
		System.out.println("removeLast(): " + list.removeLast());     // 30
		System.out.println("removeLast(): " + list.removeLast());     // 20
		System.out.println("On an empty list: " + list.removeLast()); // null
		list.print();                    // [header] <-> [trailer]  (size = 0)
	}
}

/* Expected output:
Sentinel List: [header] <-> [trailer]  (size = 0)
Sentinel List: [header] <-> 5 <-> 10 <-> [trailer]  (size = 2)
Sentinel List: [header] <-> 5 <-> [trailer]  (size = 1)
Sentinel List: [header] <-> 5 <-> 20 <-> 30 <-> [trailer]  (size = 3)
removeFirst(): 5
removeLast(): 30
removeLast(): 20
On an empty list: null
Sentinel List: [header] <-> [trailer]  (size = 0)
*/
