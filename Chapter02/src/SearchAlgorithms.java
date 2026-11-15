// Comparing linear search O(n) with binary search O(log n) (Slides 39, 40, 41).
public class SearchAlgorithms {

	// Checks one element at a time from the start; each step rules out only one element: O(n)
	static int linearSearch(int[] a, int target) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == target) return i;
		return -1;
	}

	// The array must be SORTED. Each round halves the range: O(log n)
	static int binarySearch(int[] a, int target) {
		int lo = 0, hi = a.length - 1;
		while (lo <= hi) {
			int mid = (lo + hi) / 2;   // for very large arrays lo + (hi - lo) / 2 is safer
			if (a[mid] == target) return mid;
			if (a[mid] < target) lo = mid + 1;
			else hi = mid - 1;
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] a = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

		System.out.println("linearSearch(a, 23) = " + linearSearch(a, 23));  // 5 (6 comparisons)
		System.out.println("binarySearch(a, 23) = " + binarySearch(a, 23));  // 5 (3 rounds)
		System.out.println("linearSearch(a, 40) = " + linearSearch(a, 40));  // -1 (10 comparisons)
		System.out.println("binarySearch(a, 40) = " + binarySearch(a, 40));  // -1 (4 rounds)
	}
}

/* Expected output:
linearSearch(a, 23) = 5
binarySearch(a, 23) = 5
linearSearch(a, 40) = -1
binarySearch(a, 40) = -1
*/
