import java.util.Arrays;

// Reference or copy? java.util.Arrays and shallow/deep copies of a 2D array.
public class ArrayCopying {

	public static void main(String[] args) {
		// 1) = copies only the reference, Arrays.copyOf creates a new array
		int[] arr = {1, 2, 3, 4, 5};
		int[] ref = arr;                                  // same object
		int[] copy = Arrays.copyOf(arr, arr.length);      // new object, O(n)
		ref[0] = 99;
		System.out.println("arr  = " + Arrays.toString(arr));     // [99, 2, 3, 4, 5]
		System.out.println("ref  = " + Arrays.toString(ref));     // [99, 2, 3, 4, 5]
		System.out.println("copy = " + Arrays.toString(copy));    // [1, 2, 3, 4, 5]

		// 2) == compares references, Arrays.equals compares contents
		int[] a = {1, 2, 3};
		int[] b = {1, 2, 3};
		System.out.println("a == b              : " + (a == b));            // false
		System.out.println("Arrays.equals(a, b) : " + Arrays.equals(a, b)); // true
		System.out.println("println(a) prints   : " + a);                   // [I@... (type@address)

		// 3) Other ready-made operations
		int[] c = new int[5];
		Arrays.fill(c, 7);
		System.out.println("fill(c, 7)          : " + Arrays.toString(c));
		System.out.println("copyOf(a, 5)        : " + Arrays.toString(Arrays.copyOf(a, 5)));
		int[] d = {9, 4, 7, 1, 5};
		Arrays.sort(d);                                   // in place, ascending order
		System.out.println("sort(d)             : " + Arrays.toString(d));
		System.out.println("binarySearch(d, 7)  : " + Arrays.binarySearch(d, 7)); // index 3
		System.out.println("binarySearch(d, 6)  : " + Arrays.binarySearch(d, 6)); // absent -> negative

		// 4) Shallow and deep copies of a 2D array
		int[][] m = { {1, 2}, {3, 4} };
		int[][] s = m.clone();          // shallow copy: rows are shared
		s[0][0] = 9;                    // m[0][0] is 9 too!
		s[1] = new int[] {7, 8};        // only s changes
		int[][] deep = new int[2][];    // deep copy:
		for (int i = 0; i < 2; i++)
			deep[i] = m[i].clone();     // rows are copied too
		deep[0][1] = 5;                 // m is not affected
		System.out.println("m    = " + Arrays.deepToString(m));  // [[9, 2], [3, 4]]
		System.out.println("s    = " + Arrays.deepToString(s));  // [[9, 2], [7, 8]]
		System.out.println("deep = " + Arrays.deepToString(deep)); // [[9, 5], [3, 4]]
	}
}

/* Expected output:
arr  = [99, 2, 3, 4, 5]
ref  = [99, 2, 3, 4, 5]
copy = [1, 2, 3, 4, 5]
a == b              : false
Arrays.equals(a, b) : true
println(a) prints   : [I@681a9515
fill(c, 7)          : [7, 7, 7, 7, 7]
copyOf(a, 5)        : [1, 2, 3, 0, 0]
sort(d)             : [1, 4, 5, 7, 9]
binarySearch(d, 7)  : 3
binarySearch(d, 6)  : -4
m    = [[9, 2], [3, 4]]
s    = [[9, 2], [7, 8]]
deep = [[9, 5], [3, 4]]
*/
