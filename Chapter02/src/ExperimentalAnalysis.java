// Experimental analysis and the doubling experiment (Slides 25, 26).
// n doubles each time; for an O(n^2) method the time grows about 4 times.
// Note: times depend on the machine, the JVM and the load; the first lines may be
// noisy because of JIT warm-up.
public class ExperimentalAnalysis {

	// O(n^2): on an array without duplicates (worst case) makes n(n-1)/2 comparisons
	static boolean hasDuplicates(int[] a) {
		for (int i = 0; i < a.length; i++)
			for (int j = i + 1; j < a.length; j++)
				if (a[i] == a[j])
					return true;
		return false;
	}

	public static void main(String[] args) {
		for (int n = 1000; n <= 64000; n *= 2) {
			int[] a = new int[n];
			for (int i = 0; i < n; i++) a[i] = i; // no duplicates
			long start = System.nanoTime();
			hasDuplicates(a);                    // the work being timed
			long elapsed = System.nanoTime() - start;  // ns
			System.out.println(n + " " + elapsed / 1e6 + " ms");
		}
	}
}

/* Note: the output of this program varies on every run (time measurement, random numbers
   or thread order); below is one sample run. */
/* Expected output:
1000 1.8129 ms
2000 0.8821 ms
4000 6.0104 ms
8000 5.0856 ms
16000 22.5603 ms
32000 90.4831 ms
64000 370.9469 ms
*/
