// Circular queue: an array with a front index and a size counter
// The rear index is not stored; when needed it is computed as (front + size) % data.length.
public class CircularQueue<E> {

	private E[] data;        // stores the items
	private int front = 0;   // index of the first item
	private int size = 0;    // number of items

	@SuppressWarnings("unchecked")
	public CircularQueue(int capacity) {
		data = (E[]) new Object[capacity];
	}

	public int size()        { return size; }
	public boolean isEmpty() { return size == 0; }
	public boolean isFull()  { return size == data.length; }   // the size counter tells full from empty
	public E first()         { return isEmpty() ? null : data[front]; }

	// Insert at the rear (enqueue): error if full, O(1)
	public void enqueue(E item) {
		if (isFull())
			throw new IllegalStateException("full");
		int avail = (front + size) % data.length;   // next free slot, wraps around past the end
		data[avail] = item;
		size++;
	}

	// Remove the front item (dequeue), O(1)
	public E dequeue() {
		if (isEmpty())
			throw new IllegalStateException("empty");
		E item = data[front];
		data[front] = null;               // drop the reference
		front = (front + 1) % data.length;
		size--;
		return item;
	}

	// Slide 19: an enqueue that doubles the capacity instead of failing on a full queue (amortized O(1))
	public void enqueueWithResize(E item) {
		if (size == data.length) resize(2 * data.length);
		data[(front + size) % data.length] = item;
		size++;
	}

	// Copies the items in queue order to the start of the new array (Arrays.copyOf would break the order)
	private void resize(int newCap) {
		@SuppressWarnings("unchecked")
		E[] temp = (E[]) new Object[newCap];
		for (int k = 0; k < size; k++)
			temp[k] = data[(front + k) % data.length];
		data = temp;
		front = 0;
	}

	// Raw contents of the array (empty slots "_") and the front/size values
	public void showArray() {
		StringBuilder sb = new StringBuilder("[");
		for (int i = 0; i < data.length; i++) {
			sb.append(data[i] == null ? "_" : data[i]);
			if (i < data.length - 1) sb.append(", ");
		}
		System.out.println("  data = " + sb + "]  front = " + front + "  size = " + size);
	}

	public static void main(String[] args) {
		// Slide 14: N = 5
		CircularQueue<Integer> queue = new CircularQueue<>(5);
		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);
		System.out.println("dequeue() -> " + queue.dequeue());   // 10
		System.out.println("dequeue() -> " + queue.dequeue());   // 20
		queue.enqueue(40);
		queue.enqueue(50);
		queue.enqueue(60);   // (2 + 3) % 5 = 0: wraps around to the start
		queue.enqueue(70);   // (2 + 4) % 5 = 1
		queue.showArray();
		System.out.println("Full? " + queue.isFull() + "  first() = " + queue.first());

		// Slide 17: inserting into a full queue
		try {
			queue.enqueue(80);
		} catch (IllegalStateException e) {
			System.out.println("enqueue(80): " + e.getMessage());
		}

		// Items leave in the order they arrived (FIFO): 30 40 50 60 70
		System.out.print("Order out:");
		while (!queue.isEmpty())
			System.out.print(" " + queue.dequeue());
		System.out.println();
		queue.showArray();

		// Slide 19: growing a full, wrapped-around queue (array: C D A B, front = 2)
		CircularQueue<String> q2 = new CircularQueue<>(4);
		q2.enqueue("X");
		q2.enqueue("Y");
		q2.enqueue("A");
		q2.enqueue("B");
		q2.dequeue();
		q2.dequeue();
		q2.enqueue("C");
		q2.enqueue("D");
		System.out.println("Before resizing:");
		q2.showArray();
		q2.enqueueWithResize("E");
		System.out.println("After enqueueWithResize(E):");
		q2.showArray();
	}
}

/* Expected output:
dequeue() -> 10
dequeue() -> 20
  data = [60, 70, 30, 40, 50]  front = 2  size = 5
Full? true  first() = 30
enqueue(80): full
Order out: 30 40 50 60 70
  data = [_, _, _, _, _]  front = 2  size = 0
Before resizing:
  data = [C, D, A, B]  front = 2  size = 4
After enqueueWithResize(E):
  data = [A, B, C, D, E, _, _, _]  front = 0  size = 5
*/
