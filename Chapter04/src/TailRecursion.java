// Tail recursion: the recursive call is the last thing the method does.
// Such a method is easily turned into a loop: the parameters become variables, the base case the loop condition.
// Note: the Java compiler does not turn tail calls into loops on its own; the stack still grows.
public class TailRecursion {

	// Not tail recursive: the multiplication happens after the call returns
	static int factorial(int n) {
		if (n <= 1) return 1;
		return n * factorial(n - 1);
	}

	// Tail recursive: the multiplication comes first, the last step is the call
	static int factTail(int n, int acc) {
		if (n <= 1) return acc;   // base case
		return factTail(n - 1, n * acc);  // last step
	}

	// The same computation with a loop: O(1) stack depth
	static int factLoop(int n) {
		int acc = 1;
		while (n > 1) {   // while not the base case
			acc = n * acc;  // the call's new
			n = n - 1;      //   arguments
		}
		return acc;       // base: return acc
	}

	public static void main(String[] args) {
		System.out.println(factorial(4));       // 24
		System.out.println(factTail(4, 1));     // 24
		System.out.println(factLoop(4));        // 24
		System.out.println(factLoop(12));       // 479001600 (13! does not fit in an int)
	}
}

/* Expected output:
24
24
24
479001600
*/
