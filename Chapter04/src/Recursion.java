// Recursion and its cost (Slides 47, 48, 49).
public class Recursion {

	static int callCount = 0;   // counts the calls to fib

	// T(n) = T(n - 1) + c -> n calls: O(n) time, O(n) stack memory
	static int factorial(int n) {
		if (n <= 1)
			return 1;               // base case
		return n * factorial(n - 1);
	}

	// Each call makes two calls; the same subproblems are solved again: exponential time
	static int fib(int n) {
		callCount++;
		if (n <= 1) return n;
		return fib(n - 1) + fib(n - 2);
	}

	// The same value with a loop: O(n) time, O(1) extra space
	static int fibLoop(int n) {
		int prev = 0, current = 1;
		if (n == 0) return 0;
		for (int i = 2; i <= n; i++) {
			int next = prev + current;
			prev = current;
			current = next;
		}
		return current;
	}

	public static void main(String[] args) {
		System.out.println(factorial(4));   // 24

		int[] ns = {4, 10, 20, 30};
		for (int n : ns) {
			callCount = 0;
			int result = fib(n);
			System.out.println("fib(" + n + ") = " + result + ", call count = " + callCount
					+ ", fibLoop = " + fibLoop(n));
		}
		// fib(4) -> 9 calls; when n grows by 10, the call count grows about 1.6^10 = 120 times
	}
}

/* Expected output:
24
fib(4) = 3, call count = 9, fibLoop = 3
fib(10) = 55, call count = 177, fibLoop = 55
fib(20) = 6765, call count = 21891, fibLoop = 6765
fib(30) = 832040, call count = 2692537, fibLoop = 832040
*/
