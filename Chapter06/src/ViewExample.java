import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.List;

// A copy, a view, or unmodifiable?
// subList, List.of / List.copyOf, Collections.unmodifiableList and Arrays.asList.
public class ViewExample {
	public static void main(String[] args) {
		subListView();
		unmodifiableAndView();
		arraysAsList();
	}

	// subList is not a copy but a view onto the range [1, 3) of the backing list
	static void subListView() {
		System.out.println("--- subList ---");
		List<String> l = new ArrayList<>(List.of("A", "B", "C", "D", "E"));
		List<String> sub = l.subList(1, 3);
		System.out.println(sub);   // [B, C]
		sub.set(0, "X");           // in the backing list l[1] = X
		sub.add("Y");              // inserted at index 3 of l
		System.out.println(l);     // [A, X, C, Y, D, E]
		sub.clear();               // the elements in the view are removed from the backing list
		System.out.println(l);     // [A, D, E]

		// If l itself changes structurally, the old view becomes invalid
		l.add("F");
		try {
			System.out.println(sub);
		} catch (ConcurrentModificationException e) {
			System.out.println("Old view -> ConcurrentModificationException");
		}
	}

	// A read-only view != an unmodifiable list
	static void unmodifiableAndView() {
		System.out.println("--- List.of, copy, unmodifiableList ---");
		List<String> fixed = List.of("Ann", "Dan");
		try {
			fixed.add("Ben");
		} catch (UnsupportedOperationException e) {
			System.out.println("fixed.add -> UnsupportedOperationException");
		}
		List<String> copy = new ArrayList<>(fixed);   // mutable copy
		copy.add("Ben");
		System.out.println(fixed + " " + copy);       // [Ann, Dan] [Ann, Dan, Ben]

		List<String> view = Collections.unmodifiableList(copy);
		List<String> snapshot = List.copyOf(copy);    // a truly unmodifiable copy
		try {
			view.set(0, "Eve");
		} catch (UnsupportedOperationException e) {
			System.out.println("view.set -> UnsupportedOperationException");
		}
		copy.set(0, "Eve");          // the underlying list can still change
		System.out.println("view:     " + view);       // [Eve, Dan, Ben]
		System.out.println("snapshot: " + snapshot);   // [Ann, Dan, Ben]
	}

	// Arrays.asList does not copy the array: a fixed-size list sharing the array's memory
	static void arraysAsList() {
		System.out.println("--- Arrays.asList ---");
		String[] array = {"a", "b", "c"};
		List<String> list = Arrays.asList(array);
		list.set(0, "x");      // array[0] is now "x" too
		array[2] = "z";        // the list changes too
		System.out.println(list + " " + Arrays.toString(array));   // [x, b, z] [x, b, z]
		try {
			list.add("d");     // the size is fixed
		} catch (UnsupportedOperationException e) {
			System.out.println("list.add -> UnsupportedOperationException");
		}
		List<String> copy = new ArrayList<>(list);   // independent copy
		copy.add("d");
		System.out.println(list + " " + copy);       // [x, b, z] [x, b, z, d]
	}
}

/* Expected output:
--- subList ---
[B, C]
[A, X, C, Y, D, E]
[A, D, E]
Old view -> ConcurrentModificationException
--- List.of, copy, unmodifiableList ---
fixed.add -> UnsupportedOperationException
[Ann, Dan] [Ann, Dan, Ben]
view.set -> UnsupportedOperationException
view:     [Eve, Dan, Ben]
snapshot: [Ann, Dan, Ben]
--- Arrays.asList ---
[x, b, z] [x, b, z]
list.add -> UnsupportedOperationException
[x, b, z] [x, b, z, d]
*/
