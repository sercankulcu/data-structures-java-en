// Generic class example (Slide 14).
// T is the type parameter, fixed when the object is created.
public class Box<T> {
	private T item;
	public void put(T x) { item = x; }
	public T get() { return item; }

	public static void main(String[] args) {
		Box<String> b = new Box<>();
		b.put("data");
		String s = b.get();     // no cast needed
		System.out.println("b.get() = " + s);

		Box<Integer> m = new Box<>();
		m.put(42);              // int -> Integer (autoboxing)
		// m.put("x");          // COMPILE-TIME ERROR: Box<Integer> does not accept a String
		int num = m.get();      // Integer -> int
		System.out.println("m.get() + 1 = " + (num + 1));
	}
}

/* Expected output:
b.get() = data
m.get() + 1 = 43
*/
