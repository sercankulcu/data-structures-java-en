// Class that implements the Stack interface with an array (Slides 19, 20).
// Every operation takes a constant number of steps: O(1).
public class ArrayStack<E> implements Stack<E> {
	private E[] data;         // the elements
	private int t = -1;       // index of the top element (-1 for an empty stack)

	@SuppressWarnings("unchecked")  // Java does not allow new E[]; an Object[] is cast
	public ArrayStack(int capacity) {
		data = (E[]) new Object[capacity];
	}

	public int size() { return t + 1; }
	public boolean isEmpty() { return t == -1; }

	public E top() {
		if (isEmpty()) return null;
		return data[t];
	}

	public void push(E e) {
		if (size() == data.length)
			throw new IllegalStateException("full");
		data[++t] = e;        // increment first, then write
	}

	public E pop() {
		if (isEmpty()) return null;
		E e = data[t];
		data[t--] = null;     // clear for GC
		return e;
	}

	public static void main(String[] args) {
		Stack<Integer> s = new ArrayStack<>(4);  // capacity 4, t = -1
		s.push(5); s.push(8);
		System.out.println(s.pop());             // 8 (LIFO)
		s.push(3);                               // final state: [5, 3], t = 1
		System.out.println("top = " + s.top() + ", size = " + s.size());
	}
}

/* Expected output:
8
top = 3, size = 2
*/
