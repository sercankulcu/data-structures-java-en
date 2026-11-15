// Common run-time errors with arrays.
public class ArrayErrors {

	public static void main(String[] args) {
		// 1) Index out of bounds: valid indices are 0 .. length - 1
		int[] arr = new int[5];
		try {
			arr[5] = 1;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Error: " + e.getMessage()); // Index 5 out of bounds for length 5
		}

		// Checking the index before access
		int index = 7;
		if (index >= 0 && index < arr.length) {
			System.out.println("Value: " + arr[index]);
		} else {
			System.out.println("Invalid index: " + index);
		}

		// 2) Covariance: a String[] can be used as an Object[];
		//    an assignment of the wrong type is caught only at run time
		String[] names = {"Ann", "Alice"};
		Object[] objects = names;       // compiles
		try {
			objects[0] = 42;            // compiles, but throws at run time
		} catch (ArrayStoreException e) {
			System.out.println("Error: ArrayStoreException (" + e.getMessage() + ")");
		}

		// 3) In a jagged array, a row not yet created is null
		int[][] m = new int[3][];
		try {
			m[0][0] = 1;
		} catch (NullPointerException e) {
			System.out.println("Error: NullPointerException, m[0] = " + m[0]);
		}
		m[0] = new int[2];              // the row must be created first
		m[0][0] = 1;
		System.out.println("m[0][0] = " + m[0][0]);
	}
}

/* Expected output:
Error: Index 5 out of bounds for length 5
Invalid index: 7
Error: ArrayStoreException (java.lang.Integer)
Error: NullPointerException, m[0] = null
m[0][0] = 1
*/
