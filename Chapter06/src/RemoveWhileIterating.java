import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

// Removing while iterating: list.remove inside for-each -> ConcurrentModificationException
// (fail-fast). The right way is it.remove() or removeIf.
public class RemoveWhileIterating {
	static List<String> newList() {
		List<String> names = new ArrayList<>();
		names.add("Ann");
		names.add("Ben");
		names.add("Alice");   // 3 structural changes: modCount = 3
		return names;
	}

	public static void main(String[] args) {
		// Wrong: the list is changed behind the iterator's back
		List<String> names = newList();
		try {
			for (String s : names) {
				if (s.startsWith("A"))
					names.remove(s);   // modCount goes up, the iterator does not know
			}
		} catch (ConcurrentModificationException e) {
			System.out.println("Wrong: ConcurrentModificationException");
		}
		// "Ann" was removed, "Ben" shifted left and the error came before it was ever visited
		System.out.println("Half-done list: " + names);   // [Ben, Alice]

		// Right 1: the iterator's own remove() keeps the counters equal
		names = newList();
		Iterator<String> it = names.iterator();
		while (it.hasNext()) {
			String s = it.next();
			if (s.startsWith("A"))
				it.remove();
		}
		System.out.println("With it.remove(): " + names);   // [Ben]

		// it.remove() may be called only once per next()
		names = newList();
		it = names.iterator();
		it.next();
		it.remove();
		try {
			it.remove();
		} catch (IllegalStateException e) {
			System.out.println("Second it.remove() -> IllegalStateException");
		}

		// Right 2: briefly, removeIf
		names = newList();
		names.removeIf(s -> s.startsWith("A"));
		System.out.println("With removeIf: " + names);   // [Ben]
	}
}

/* Expected output:
Wrong: ConcurrentModificationException
Half-done list: [Ben, Alice]
With it.remove(): [Ben]
Second it.remove() -> IllegalStateException
With removeIf: [Ben]
*/
