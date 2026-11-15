// Binary recursion and repeated work: fib(n) solves the same subproblems over and over.
// Memoization computes each value once; the loop version uses O(1) extra space.
public class FibonacciMemo {

	static long fibCalls = 0;

	// 2 F(n + 1) - 1 calls: exponential time
	static int fib(int n) {
		fibCalls++;
		if (n <= 1) return n;    // base case
		return fib(n - 1) + fib(n - 2);
	}

	static long[] memo = new long[91];   // 0: not computed yet
	static int memoCalls = 0;

	// Computed at most once for each n: O(n) time, O(n) memory
	static long fibMemo(int n) {
		memoCalls++;
		if (n <= 1) return n;
		if (memo[n] != 0) return memo[n];
		memo[n] = fibMemo(n - 1) + fibMemo(n - 2);
		return memo[n];
	}

	// O(n) time, O(1) extra space
	static long fibLoop(int n) {
		long a = 0, b = 1;              // F(0), F(1)
		for (int i = 0; i < n; i++) {
			long t = a + b;  a = b;  b = t;
		}
		return a;
	}

	public static void main(String[] args) {
		System.out.println(fib(4));     // 3

		int[] ns = {5, 10, 20, 30};
		for (int n : ns) {
			fibCalls = 0;
			int f = fib(n);
			System.out.println("fib(" + n + ") = " + f + ", calls: " + fibCalls);
		}
		// 15, 177, 21891, 2692537 calls

		memoCalls = 0;
		System.out.println("fibMemo(40) = " + fibMemo(40) + ", calls: " + memoCalls);  // 102334155, 79
		System.out.println("fibLoop(90) = " + fibLoop(90));   // 2880067194370816120
	}
}

/* Expected output:
3
fib(5) = 5, calls: 15
fib(10) = 55, calls: 177
fib(20) = 6765, calls: 21891
fib(30) = 832040, calls: 2692537
fibMemo(40) = 102334155, calls: 79
fibLoop(90) = 2880067194370816120
*/
