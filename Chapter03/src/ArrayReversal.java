import java.util.Arrays;

// Reversing an array: in place (O(1) extra memory) and by copying into a new array (O(n) extra memory).
public class ArrayReversal {

	public static void main(String[] args) {
		int[] arr = {3, 8, 1, 9, 4, 6};
		System.out.println("Original array : " + Arrays.toString(arr));

		int[] result = reversedCopy(arr);       // arr does not change
		System.out.println("Reversed copy  : " + Arrays.toString(result));
		System.out.println("Original array : " + Arrays.toString(arr));

		reverse(arr);                           // the array itself changes
		System.out.println("In-place       : " + Arrays.toString(arr)); // [6, 4, 9, 1, 8, 3]
	}

	// Swap from both ends inward: n/2 (rounded down) swaps -> O(n) time, O(1) extra memory
	static void reverse(int[] arr) {
		int start = 0;
		int end = arr.length - 1;
		while (start < end) {
			// swap the two outermost elements
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;   // move inward
			end--;
		}
	}

	// Copy from back to front into a new array: O(n) time, O(n) extra memory
	static int[] reversedCopy(int[] arr) {
		int n = arr.length;
		int[] result = new int[n];
		for (int i = 0; i < n; i++)
			result[i] = arr[n - 1 - i];
		return result;
	}
}

/* Expected output:
Original array : [3, 8, 1, 9, 4, 6]
Reversed copy  : [6, 4, 9, 1, 8, 3]
Original array : [3, 8, 1, 9, 4, 6]
In-place       : [6, 4, 9, 1, 8, 3]
*/
