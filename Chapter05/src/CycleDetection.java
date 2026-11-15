// Floyd's cycle detection: the slow pointer moves one step, the fast pointer two.
// If there is a cycle, the two meet inside it; otherwise fast reaches null.
// Time O(n), extra memory O(1). The cycle does not have to lead back to the head.
public class CycleDetection {

	// Node class
	static class Node {
		int data;
		Node next;

		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	static boolean hasCycle(Node head) {
		Node slow = head, fast = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;           // 1 step
			fast = fast.next.next;      // 2 steps
			if (slow == fast) return true;
		}
		return false;
	}

	// Builds the list 1 -> 2 -> ... -> n; if cycleStart > 0, the last node is linked to that node.
	static Node buildList(int n, int cycleStart) {
		Node[] d = new Node[n];
		for (int i = 0; i < n; i++) {
			d[i] = new Node(i + 1);
			if (i > 0) d[i - 1].next = d[i];
		}
		if (cycleStart > 0)
			d[n - 1].next = d[cycleStart - 1];
		return d[0];
	}

	public static void main(String[] args) {
		// 1 -> 2 -> 3 -> 4 -> 5 -> 6 and 6 points back to 3
		System.out.println("1..6, 6 -> 3: " + hasCycle(buildList(6, 3)));       // true
		// A list without a cycle: 1 -> 2 -> ... -> 6 -> null
		System.out.println("1..6, no cycle: " + hasCycle(buildList(6, 0)));     // false
		// Edge cases: an empty list and a single node pointing to itself
		System.out.println("Empty list: " + hasCycle(null));                    // false
		System.out.println("Single node, 1 -> 1: " + hasCycle(buildList(1, 1))); // true
	}
}

/* Expected output:
1..6, 6 -> 3: true
1..6, no cycle: false
Empty list: false
Single node, 1 -> 1: true
*/
