// Linear search in an unsorted array: best case O(1), worst case O(n).
public class LinearSearch {

	public static void main(String[] args) {
		int[] arr = {7, 2, 9, 5, 1, 8};
		System.out.println("linearSearch(arr, 5) = " + linearSearch(arr, 5)); // true, 4 comparisons
		System.out.println("linearSearch(arr, 3) = " + linearSearch(arr, 3)); // false, 6 comparisons
	}

	// The elements are compared with the target one by one, from first to last
	static boolean linearSearch(int[] arr, int target) {
		for (int x : arr)
			if (x == target)
				return true; // found, the remaining elements are not examined
		return false;
	}
}

/* Expected output:
linearSearch(arr, 5) = true
linearSearch(arr, 3) = false
*/
