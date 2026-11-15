// The call stack is limited: every call takes up a frame.
// If the depth grows too large, a StackOverflowError occurs. The size depends on the JVM (set with -Xss).
public class StackOverflowDemo {

	static long sumTo(int n) {        // 1 + 2 + ... + n
		if (n == 0) return 0;
		return n + sumTo(n - 1);
	}

	public static void main(String[] args) {
		System.out.println(sumTo(10_000));     // 50005000

		try {
			System.out.println(sumTo(1_000_000));
		} catch (StackOverflowError e) {
			// We catch the error so the program does not stop; normally it would crash here.
			System.out.println("sumTo(1_000_000): StackOverflowError");
		}

		// The same sum with a loop or with the formula needs only constant stack depth.
		long n = 1_000_000;
		System.out.println(n * (n + 1) / 2);   // 500000500000
	}
}

/* Expected output:
50005000
sumTo(1_000_000): StackOverflowError
500000500000
*/
