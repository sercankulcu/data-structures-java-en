import java.util.Arrays;

// The difference between primitive types and reference types (Slides 12, 13, 53, 54).
// Rule: = copies the value of a primitive, but the address of a reference.
public class ReferenceCopying {

	public static void main(String[] args) {

		// Slide 13: value or reference?
		int x = 5;
		int y = x;          // a copy of the value is taken
		y = 7;              // only y changes; x is still 5
		int[] a = {1, 2, 3};
		int[] b = a;        // the reference is copied, not the array
		b[0] = 9;           // the same object changes: a[0] becomes 9 too (aliasing)
		b = new int[2];     // b refers to a new object; a is not affected
		System.out.println(x + " " + a[0]);   // 5 9
		System.out.println("y = " + y + ", b = " + Arrays.toString(b));

		// Slide 54: one-step access to an array by index
		int[] d = {7, 2, 9, 5, 1};   // 5-element array, indices 0..4
		int z = d[2];                // z = 9
		d[4] = 8;                    // the value at index 4 is updated
		System.out.println("d[2] = " + z + ", d = " + Arrays.toString(d));

		// Slide 53: == compares references, Arrays.equals compares contents
		int[] p = {1, 2, 3};
		int[] q = {1, 2, 3};
		System.out.println("p == q          : " + (p == q));             // false
		System.out.println("Arrays.equals   : " + Arrays.equals(p, q));  // true
	}
}

/* Expected output:
5 9
y = 7, b = [0, 0]
d[2] = 9, d = [7, 2, 9, 5, 8]
p == q          : false
Arrays.equals   : true
*/
