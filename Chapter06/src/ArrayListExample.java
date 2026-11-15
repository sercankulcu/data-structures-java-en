import java.util.ArrayList;

// ArrayList: a growable array. Its operations and their costs.
public class ArrayListExample {
	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();   // an array of capacity 10 on the first add
		list.add("Ann");           // insert at the end: amortized O(1)
		System.out.println(list);            // [Ann]
		list.add("Dan");
		System.out.println(list);            // [Ann, Dan]
		list.add(0, "Ben");        // insert at the front: every element shifts right, O(n)
		System.out.println(list);            // [Ben, Ann, Dan]
		String s = list.get(1);    // direct access by index: O(1)
		System.out.println("get(1) = " + s); // Ann
		list.remove(0);            // remove from the front: elements shift left, O(n)
		System.out.println(list);            // [Ann, Dan]
		System.out.println("size() = " + list.size());   // 2 (not the capacity)

		// Other basic methods
		String old = list.set(1, "Alice");        // O(1), returns the old element
		System.out.println("set(1): " + old + " -> " + list);          // Dan -> [Ann, Alice]
		System.out.println("contains(Ann): " + list.contains("Ann"));  // O(n), true
		System.out.println("indexOf(Dan): " + list.indexOf("Dan"));    // absent: -1

		// Removal does not shrink the capacity by itself; trimToSize cuts it down to size
		list.trimToSize();
		list.clear();
		System.out.println("empty after clear? " + list.isEmpty());   // true
	}
}

/* Expected output:
[Ann]
[Ann, Dan]
[Ben, Ann, Dan]
get(1) = Ann
[Ann, Dan]
size() = 2
set(1): Dan -> [Ann, Alice]
contains(Ann): true
indexOf(Dan): -1
empty after clear? true
*/
