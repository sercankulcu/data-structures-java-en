// Recursion on a linked list: a list is either empty (null) or a node followed by the rest of the list.
public class LinkedListRecursion {

	static class Node {
		int data;
		Node next;
		Node(int data, Node next) { this.data = data; this.next = next; }
	}

	static int length(Node node) {
		if (node == null) return 0;       // empty list
		return 1 + length(node.next);     // 1 + the rest
	}

	// Print before the call: front to back
	static void print(Node node) {
		if (node == null) return;
		System.out.print(node.data + " ");
		print(node.next);
	}

	// Print after the call: back to front (the call stack provides the way back)
	static void printReverse(Node node) {
		if (node == null) return;
		printReverse(node.next);  // the rest first
		System.out.print(node.data + " ");
	}

	public static void main(String[] args) {
		Node head = new Node(7, new Node(3, new Node(9, null)));   // head -> 7 -> 3 -> 9 -> null

		System.out.println(length(head));   // 3
		print(head);                        // 7 3 9
		System.out.println();
		printReverse(head);                 // 9 3 7
		System.out.println();
	}
}

/* Expected output:
3
7 3 9
9 3 7
*/
