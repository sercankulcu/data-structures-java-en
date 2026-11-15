import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

// CopyOnWriteArrayList: every write copies the internal array (O(n)).
// An iterator walks the array as it was when the iterator was created (a snapshot).
public class CopyOnWriteArrayListExample {
	public static void main(String[] args) {
		List<String> list = new CopyOnWriteArrayList<>(List.of("a", "b", "c"));

		Iterator<String> it = list.iterator();    // the iterator sees array A
		System.out.println("it.next() = " + it.next());   // a
		list.add("d");                            // new array B = copy + "d"
		System.out.print("The old iterator carries on: ");
		while (it.hasNext()) {
			System.out.print(it.next() + " ");    // b c ("d" is not seen, no error)
		}
		System.out.println();
		System.out.println("A new iterator: " + list);   // [a, b, c, d]

		// Writing to the list while iterating is allowed: the loop runs over a snapshot
		for (String s : list) {
			if (s.equals("b"))
				list.remove(s);
		}
		System.out.println("After removing while iterating: " + list);   // [a, c, d]

		// Removing through the iterator is not supported
		try {
			Iterator<String> it2 = list.iterator();
			it2.next();
			it2.remove();
		} catch (UnsupportedOperationException e) {
			System.out.println("it.remove() -> UnsupportedOperationException");
		}

		// Comparison: the same situation in an ArrayList fails fast
		List<String> al = new ArrayList<>(List.of("a", "b", "c"));
		Iterator<String> it3 = al.iterator();
		it3.next();
		al.add("d");
		try {
			it3.next();
		} catch (ConcurrentModificationException e) {
			System.out.println("ArrayList -> ConcurrentModificationException");
		}
	}
}

/* Expected output:
it.next() = a
The old iterator carries on: b c
A new iterator: [a, b, c, d]
After removing while iterating: [a, c, d]
it.remove() -> UnsupportedOperationException
ArrayList -> ConcurrentModificationException
*/
