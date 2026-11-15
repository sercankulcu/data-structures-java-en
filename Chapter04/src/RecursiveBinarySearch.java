// Recursive binary search: each call halves the range.
// The calls form a chain, not a tree: at most floor(log2 n) + 1 rounds, O(log n).
public class RecursiveBinarySearch {

	static int binarySearch(int[] a, int x, int lo, int hi) {
		if (lo > hi) return -1;       // base: empty range
		int mid = (lo + hi) / 2;
		if (a[mid] == x) return mid;  // base: found
		if (x < a[mid])
			return binarySearch(a, x, lo, mid - 1); // left half
		return binarySearch(a, x, mid + 1, hi);   // right half
	}

	public static void main(String[] args) {
		int[] a = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};   // must be sorted
		System.out.println(binarySearch(a, 23, 0, 9));      // 5
		System.out.println(binarySearch(a, 91, 0, 9));      // 9
		System.out.println(binarySearch(a, 40, 0, 9));      // -1
	}
}

/* Expected output:
5
9
-1
*/
