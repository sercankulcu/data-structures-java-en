// Finding the common elements of two arrays: nested loop, n*m comparisons -> O(n*m), O(n^2) if n = m.
public class MatchingElements {

	public static void main(String[] args) {
		int[] arr1 = {3, 7, 5};
		int[] arr2 = {5, 1, 3, 8};
		printMatches(arr1, arr2);   // 3 x 4 = 12 comparisons, 2 matches
	}

	static void printMatches(int[] arr1, int[] arr2) {
		for (int x : arr1)          // n times
			for (int y : arr2)      // m times
				if (x == y)
					System.out.println("Match: " + x);
	}
}

/* Expected output:
Match: 3
Match: 5
*/
