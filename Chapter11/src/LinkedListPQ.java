// Min-priority queue: a linked list sorted from smallest to largest; the highest-priority item is at the head
public class LinkedListPQ {

	// Node: key (priority), value and the next node
	static class Node {
		int key; // smaller key = higher priority
		String value;
		Node next;

		Node(int key, String value) {
			this.key = key;
			this.value = value;
		}
	}

	private Node head; // highest-priority item
	private int n = 0; // number of items

	// Finding the position O(n), linking O(1)
	public void insert(int key, String value) {
		Node newNode = new Node(key, value);
		if (head == null || key < head.key) { // insert at the head
			newNode.next = head;
			head = newNode;
		} else {
			Node prev = head;
			// Equal keys go behind: arrival order is preserved
			while (prev.next != null && prev.next.key <= key) {
				prev = prev.next;
			}
			newNode.next = prev.next; // this link first, otherwise the list breaks
			prev.next = newNode;
		}
		n++;
	}

	// Looks at the highest-priority item: O(1); null if empty
	public String min() {
		return head == null ? null : "(" + head.key + "," + head.value + ")";
	}

	// Removes from the head: O(1); null if empty
	public String removeMin() {
		String result = min();
		if (head != null) {
			head = head.next;
			n--;
		}
		return result;
	}

	public int size() {
		return n;
	}

	public boolean isEmpty() {
		return n == 0;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("{ ");
		for (Node d = head; d != null; d = d.next) {
			sb.append("(").append(d.key).append(",").append(d.value).append(") ");
		}
		return sb.append("}").toString();
	}

	public static void main(String[] args) {
		LinkedListPQ pq = new LinkedListPQ();
		pq.insert(5, "A");
		pq.insert(9, "C");
		pq.insert(3, "B");
		System.out.println("insert x3:   " + pq);
		System.out.println("min()       = " + pq.min());
		System.out.println("removeMin() = " + pq.removeMin() + "  " + pq);
		pq.insert(7, "D");
		System.out.println("insert(7,D): " + pq);
		while (!pq.isEmpty()) {
			System.out.println("removeMin() = " + pq.removeMin() + "  " + pq);
		}
		System.out.println("removeMin() = " + pq.removeMin() + " (empty queue)");
	}
}

/* Expected output:
insert x3:   { (3,B) (5,A) (9,C) }
min()       = (3,B)
removeMin() = (3,B)  { (5,A) (9,C) }
insert(7,D): { (5,A) (7,D) (9,C) }
removeMin() = (5,A)  { (7,D) (9,C) }
removeMin() = (7,D)  { (9,C) }
removeMin() = (9,C)  { }
removeMin() = null (empty queue)
*/
