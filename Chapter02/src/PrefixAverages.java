import java.util.Arrays;

// One problem, two algorithms: prefix averages (Slides 43, 44, 45, 46).
// a[j] = (x[0] + ... + x[j]) / (j + 1)
public class PrefixAverages {

	// Recomputes the sum from the start for every j: 1 + 2 + ... + n = n(n+1)/2 additions -> O(n^2)
	static double[] prefixAverage1(double[] x) {
		int n = x.length;
		double[] a = new double[n];
		for (int j = 0; j < n; j++) {
			double total = 0;
			for (int i = 0; i <= j; i++)
				total += x[i];
			a[j] = total / (j + 1);
		}
		return a;
	}

	// Carries a running sum: n additions -> O(n)
	static double[] prefixAverage2(double[] x) {
		int n = x.length;
		double[] a = new double[n];
		double total = 0;
		for (int j = 0; j < n; j++) {
			total += x[j];
			a[j] = total / (j + 1);
		}
		return a;
	}

	public static void main(String[] args) {
		double[] x = {4, 8, 6, 2};
		System.out.println("prefixAverage1: " + Arrays.toString(prefixAverage1(x)));  // [4.0, 6.0, 6.0, 5.0], 10 additions
		System.out.println("prefixAverage2: " + Arrays.toString(prefixAverage2(x)));  // same result, 4 additions

		// Slide 46: number of additions
		long[] sizes = {10, 100, 1000, 1000000};
		for (long n : sizes)
			System.out.println("n = " + n + ": prefixAverage1 " + n * (n + 1) / 2 + " additions, prefixAverage2 " + n + " additions");
	}
}

/* Expected output:
prefixAverage1: [4.0, 6.0, 6.0, 5.0]
prefixAverage2: [4.0, 6.0, 6.0, 5.0]
n = 10: prefixAverage1 55 additions, prefixAverage2 10 additions
n = 100: prefixAverage1 5050 additions, prefixAverage2 100 additions
n = 1000: prefixAverage1 500500 additions, prefixAverage2 1000 additions
n = 1000000: prefixAverage1 500000500000 additions, prefixAverage2 1000000 additions
*/
