import java.util.Arrays;

// Linear recursion: each call makes at most one recursive call.
public class LinearRecursion {

	// Sum of the first n elements: n + 1 calls, O(n)
	static int sum(int[] a, int n) {
		if (n == 0)
			return 0;                   // base case
		return sum(a, n - 1) + a[n - 1];
	}

	// Reverses a[i..j]: swap the ends, then reverse the inner part
	static void reverse(int[] a, int i, int j) {
		if (i >= j)
			return;                    // base: 0 or 1 elements
		int t = a[i]; a[i] = a[j]; a[j] = t;  // the ends
		reverse(a, i + 1, j - 1);    // the inner part
	}

	// x^n: n calls, O(n)
	static long power(long x, int n) {
		if (n == 0) return 1;
		return x * power(x, n - 1);
	}

	static int fastPowerCalls = 0;

	// x^n by halving the exponent: floor(log2 n) + 2 calls, O(log n)
	static long fastPower(long x, int n) {
		fastPowerCalls++;
		if (n == 0) return 1;           // base case
		long y = fastPower(x, n / 2);   // x^(n/2)
		if (n % 2 == 0) return y * y;   // n even
		return x * y * y;               // n odd
	}

	public static void main(String[] args) {
		int[] a = {4, 3, 6, 2};
		System.out.println(sum(a, 4));                // 15

		int[] b = {2, 7, 4, 9, 1, 6};
		reverse(b, 0, b.length - 1);
		System.out.println(Arrays.toString(b));       // [6, 1, 9, 4, 7, 2]

		System.out.println(power(2, 10));             // 1024
		System.out.println(fastPower(2, 10));         // 1024

		int[] ns = {10, 100, 1000, 1_000_000};
		for (int n : ns) {
			fastPowerCalls = 0;
			fastPower(1, n);
			System.out.println("fastPower n = " + n + ": " + fastPowerCalls + " calls");
		}
		// 5, 8, 11, 21 calls, whereas power(x, n) makes n + 1 calls
	}
}

/* Expected output:
15
[6, 1, 9, 4, 7, 2]
1024
1024
fastPower n = 10: 5 calls
fastPower n = 100: 8 calls
fastPower n = 1000: 11 calls
fastPower n = 1000000: 21 calls
*/
