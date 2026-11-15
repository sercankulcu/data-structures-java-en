import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// LinkedList: a doubly linked list. O(1) at the ends, O(n) access by index.
public class LinkedListExample {
	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>();
		list.add("B");             // add = addLast
		System.out.println(list);             // [B]
		list.addFirst("A");        // O(1), no shifting
		System.out.println(list);             // [A, B]
		list.addLast("C");         // O(1) thanks to last
		System.out.println(list);             // [A, B, C]
		String s = list.get(1);    // by walking the nodes: O(n)
		System.out.println("get(1) = " + s);  // B
		list.removeFirst();        // O(1)
		System.out.println(list);             // [B, C]
		System.out.println("size() = " + list.size());   // 2

		// Indexed loop: each get(i) walks from the nearer end -> O(n^2) in total
		List<String> l = new LinkedList<>(List.of("A", "B", "C", "D", "E", "F"));
		int n = l.size(), steps = 0;
		for (int i = 0; i < n; i++) {
			l.get(i);                          // node(i) walks
			steps += Math.min(i, n - 1 - i);   // number of links walked
		}
		System.out.println("Indexed loop, total steps: " + steps);   // 6

		// An iterator moves one link per next() -> n - 1 steps in total, O(n)
		int stepsIt = 0;
		Iterator<String> it = l.iterator();
		it.next();                             // first element: first, no walking
		while (it.hasNext()) {
			it.next();
			stepsIt++;
		}
		System.out.println("Iterator, total steps: " + stepsIt);     // 5
	}
}

/* Expected output:
[B]
[A, B]
[A, B, C]
get(1) = B
[B, C]
size() = 2
Indexed loop, total steps: 6
Iterator, total steps: 5
*/
