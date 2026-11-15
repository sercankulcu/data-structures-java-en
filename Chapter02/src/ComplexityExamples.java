// From code to complexity: loop patterns and Big-O (Slides 27, 28, 36, 37, 38, 42).
public class ComplexityExamples {

	// O(1): a single step, whatever n is
	static int first(int[] a) {
		return a[0];
	}

	// O(n): the body runs n times
	static int sum(int[] a) {
		int s = 0;
		for (int x : a)  // n times
			s += x;
		return s;
	}

	// Theta(n): n - 1 comparisons in every case
	static int arrayMax(int[] a) {
		int currentMax = a[0];
		for (int i = 1; i < a.length; i++) {
			if (a[i] > currentMax)
				currentMax = a[i];
		}
		return currentMax;
	}

	// O(log n): i doubles every round
	static int countSteps(int n) {
		int k = 0;
		for (int i = 1; i < n; i *= 2)
			k++;
		return k;
	}

	// O(n^2): n(n-1)/2 comparisons in the worst case (no duplicates)
	static boolean hasDuplicates(int[] a) {
		for (int i = 0; i < a.length; i++)
			for (int j = i + 1; j < a.length; j++)
				if (a[i] == a[j])
					return true;
		return false;
	}

	public static void main(String[] args) {
		int[] a = {7, 2, 9};
		System.out.println("first(a)    = " + first(a));            // 7
		System.out.println("sum(a)      = " + sum(a));              // 18

		int[] b = {3, 8, 2, 9, 4};
		System.out.println("arrayMax(b) = " + arrayMax(b));         // 9

		System.out.println("countSteps(16) = " + countSteps(16));         // 4 = log2 16
		System.out.println("countSteps(16000) = " + countSteps(16000));   // 14: n 1000 times larger, ~10 more rounds

		int[] c = {4, 7, 1, 7};
		int[] d = {4, 7, 1, 5};
		System.out.println("hasDuplicates(c) = " + hasDuplicates(c));     // true (a[1] == a[3])
		System.out.println("hasDuplicates(d) = " + hasDuplicates(d));     // false, 6 comparisons
	}
}

/* Expected output:
first(a)    = 7
sum(a)      = 18
arrayMax(b) = 9
countSteps(16) = 4
countSteps(16000) = 14
hasDuplicates(c) = true
hasDuplicates(d) = false
*/
