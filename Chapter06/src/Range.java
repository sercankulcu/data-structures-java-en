import java.util.Iterator;
import java.util.NoSuchElementException;

// Our own Iterable class: produces the integers in the range [start, end).
// The for-each loop quietly calls iterator(), then walks with hasNext/next.
public class Range implements Iterable<Integer> {
	private final int start, end;

	Range(int s, int e) {
		start = s;
		end = e;
	}

	@Override
	public Iterator<Integer> iterator() {
		// Anonymous inner class: each call to iterator() keeps its own cursor (k)
		return new Iterator<Integer>() {
			int k = start;

			@Override
			public boolean hasNext() {
				return k < end;
			}

			@Override
			public Integer next() {
				// Contract: next() with no element left -> NoSuchElementException
				if (k >= end)
					throw new NoSuchElementException();
				return k++;
			}
		};
	}

	public static void main(String[] args) {
		// for-each: the compiler turns this into an iterator()/hasNext()/next() loop
		for (int x : new Range(2, 5)) {
			System.out.println("x = " + x);
		}

		// The same traversal, using the iterator explicitly
		Iterator<Integer> it = new Range(2, 5).iterator();
		while (it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		System.out.println();

		// Calling next() after the elements have run out
		try {
			it.next();
		} catch (NoSuchElementException e) {
			System.out.println("No elements left: NoSuchElementException");
		}
	}
}

/* Expected output:
x = 2
x = 3
x = 4
2 3 4
No elements left: NoSuchElementException
*/
