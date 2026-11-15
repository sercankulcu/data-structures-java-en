import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Basic methods of the List interface: duplicates and null, the two remove traps,
// replaceAll / sort, and generic types with autoboxing.
public class ListDemo {
	public static void main(String[] args) {
		duplicatesAndNull();
		removeTrap();
		replaceAllAndSort();
		getAndBoxing();
	}

	// A list allows duplicates and null; indexOf finds the first occurrence, lastIndexOf the last
	static void duplicatesAndNull() {
		System.out.println("--- Duplicates and null ---");
		List<String> names = new ArrayList<>();
		names.add("Ann");
		names.add("Ann");        // duplicate: allowed
		names.add(null);         // null: allowed
		names.add("Ann");
		System.out.println(names);                      // [Ann, Ann, null, Ann]
		System.out.println(names.size());               // 4
		System.out.println(names.indexOf("Ann"));       // 0 (first occurrence)
		System.out.println(names.lastIndexOf("Ann"));   // 3
		System.out.println(names.indexOf(null));        // 2 (== is used for null)
	}

	// In a List<Integer>, an int argument is taken as an index, an Integer argument as a value
	static void removeTrap() {
		System.out.println("--- remove(int) and remove(Object) ---");
		List<Integer> nums = new ArrayList<>(List.of(10, 20, 30));
		Integer a = nums.remove(1);                       // index 1 is removed
		System.out.println("remove(1) -> " + a + ", list " + nums);   // 20, [10, 30]
		boolean b = nums.remove(Integer.valueOf(10));     // the value 10 is removed
		System.out.println("remove(Integer 10) -> " + b + ", list " + nums);  // true, [30]
		boolean c = nums.remove(Integer.valueOf(99));     // absent, the list is unchanged
		System.out.println("remove(Integer 99) -> " + c + ", list " + nums);  // false, [30]
		try {
			nums.remove(5);
		} catch (IndexOutOfBoundsException e) {
			System.out.println("remove(5) -> IndexOutOfBoundsException: " + e.getMessage());
		}
	}

	// Bulk operations with a lambda: every element changes in place / the list is sorted
	static void replaceAllAndSort() {
		System.out.println("--- replaceAll and sort ---");
		List<String> names = new ArrayList<>(List.of("Tim", "Tom", "Bob"));
		// Locale.ROOT: in a Turkish locale "Tim" would be written with a dotted capital I
		names.replaceAll(name -> name.toUpperCase(Locale.ROOT));
		List<Integer> nums = new ArrayList<>(List.of(5, 3, 1));
		nums.sort((s1, s2) -> Integer.compare(s1, s2));
		System.out.println(names + " " + nums);   // [TIM, TOM, BOB] [1, 3, 5]
	}

	// get is O(1); a type parameter cannot be primitive, so Integer boxing is used
	static void getAndBoxing() {
		System.out.println("--- get and boxing ---");
		List<String> names = new ArrayList<>();
		names.add("Ann");
		names.add("Tom");
		names.add("Bob");
		String firstName = names.get(0);   // no cast needed
		System.out.println(firstName);     // Ann
		// names.add(5);                   // compile error: the list only takes Strings

		List<Integer> nums = new ArrayList<>();
		nums.add(5);                       // autoboxing: Integer.valueOf(5)
		int x = nums.get(0);               // unboxing: .intValue()
		System.out.println("x = " + x);
		try {
			names.get(3);                  // valid indices are 0 .. size - 1
		} catch (IndexOutOfBoundsException e) {
			System.out.println("get(3) -> IndexOutOfBoundsException: " + e.getMessage());
		}
	}
}

/* Expected output:
--- Duplicates and null ---
[Ann, Ann, null, Ann]
4
0
3
2
--- remove(int) and remove(Object) ---
remove(1) -> 20, list [10, 30]
remove(Integer 10) -> true, list [30]
remove(Integer 99) -> false, list [30]
remove(5) -> IndexOutOfBoundsException: Index 5 out of bounds for length 1
--- replaceAll and sort ---
[TIM, TOM, BOB] [1, 3, 5]
--- get and boxing ---
Ann
x = 5
get(3) -> IndexOutOfBoundsException: Index 3 out of bounds for length 3
*/
