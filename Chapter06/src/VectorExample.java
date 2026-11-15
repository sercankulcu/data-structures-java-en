import java.util.ArrayDeque;
import java.util.Deque;
import java.util.EmptyStackException;
import java.util.Stack;
import java.util.Vector;

// Vector: a legacy growable array whose methods are synchronized.
// Stack: derives from Vector, a LIFO stack. New code should use ArrayDeque.
public class VectorExample {
	public static void main(String[] args) {
		System.out.println("--- Vector ---");
		Vector<Integer> v = new Vector<>();
		v.add(10);
		v.add(20);
		System.out.println(v);                          // [10, 20]
		System.out.println("get(0) = " + v.get(0));     // 10
		v.remove(0);
		System.out.println(v);                          // [20]
		System.out.println("size() = " + v.size());     // 1
		System.out.println("capacity() = " + v.capacity());   // 10

		// A compound operation ("check, then act"): individually synchronized methods
		// are not atomic together, an outside lock is needed
		synchronized (v) {
			if (!v.isEmpty())
				v.remove(0);
		}
		System.out.println("After the compound operation: " + v);   // []

		System.out.println("--- Stack ---");
		Stack<String> stack = new Stack<>();
		stack.push("A");
		stack.push("B");
		stack.push("C");
		System.out.println(stack);                              // [A, B, C] (top on the right)
		System.out.println("peek() = " + stack.peek());         // C
		System.out.println("search(A) = " + stack.search("A")); // 3 (distance from the top)
		System.out.println("pop() = " + stack.pop());           // C
		// Because it derives from Vector, it also has methods that break LIFO
		stack.add(0, "X");
		System.out.println("After add(0, X): " + stack);        // [X, A, B]
		stack.clear();
		System.out.println("empty() = " + stack.empty());       // true
		try {
			stack.pop();
		} catch (EmptyStackException e) {
			System.out.println("pop() on an empty stack -> EmptyStackException");
		}

		// The recommended stack: the Deque interface and ArrayDeque
		Deque<String> s = new ArrayDeque<>();
		s.push("A");
		s.push("B");
		System.out.println("ArrayDeque: " + s + ", pop() = " + s.pop());   // [B, A], B
	}
}

/* Expected output:
--- Vector ---
[10, 20]
get(0) = 10
[20]
size() = 1
capacity() = 10
After the compound operation: []
--- Stack ---
[A, B, C]
peek() = C
search(A) = 3
pop() = C
After add(0, X): [X, A, B]
empty() = true
pop() on an empty stack -> EmptyStackException
ArrayDeque: [B, A], pop() = B
*/
