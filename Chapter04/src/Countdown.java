// Thinking recursively: the base case and the recursive step.
// Printing before or after the call changes the order.
public class Countdown {

	static void countdown(int n) {
		if (n == 0) {     // base case
			System.out.println("Done");
			return;
		}
		System.out.println(n);
		countdown(n - 1); // recursive step
	}

	// Print first, then call: n, n-1, ..., 1
	static void countdown2(int n) {
		if (n == 0) return;
		System.out.print(n + " ");
		countdown2(n - 1);   // call after
	}

	// Call first, then print: 1, 2, ..., n (printing happens as the stack unwinds)
	static void countUp(int n) {
		if (n == 0) return;
		countUp(n - 1);      // call first
		System.out.print(n + " ");
	}

	public static void main(String[] args) {
		countdown(3);        // 3 2 1 Done (each on its own line)
		countdown2(4);       // 4 3 2 1
		System.out.println();
		countUp(4);          // 1 2 3 4
		System.out.println();
	}
}

/* Expected output:
3
2
1
Done
4 3 2 1
1 2 3 4
*/
