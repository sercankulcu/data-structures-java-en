// The call stack: every method call pushes a frame (parameters, local variables,
// return address); when the method returns its frame is popped. The last one called returns first (LIFO).
public class CallStack {

	static int depth = 0;   // number of fact frames on the stack

	static String indent() {
		return "  ".repeat(depth);
	}

	static int fact(int n) {
		depth++;
		System.out.println(indent() + "push fact(" + n + ")   stack depth: " + depth);
		int result;
		if (n <= 1)
			result = 1;
		else
			result = n * fact(n - 1);
		System.out.println(indent() + "pop  fact(" + n + ") = " + result);
		depth--;
		return result;
	}

	public static void main(String[] args) {
		System.out.println(fact(3));   // 6; maximum depth 3 (4 frames with main)
	}
}

/* Expected output:
  push fact(3)   stack depth: 1
    push fact(2)   stack depth: 2
      push fact(1)   stack depth: 3
      pop  fact(1) = 1
    pop  fact(2) = 2
  pop  fact(3) = 6
6
*/
