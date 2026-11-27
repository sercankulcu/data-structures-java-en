import java.util.Arrays;

// Priority queue with a sorted array (larger number = higher priority)
// The array is kept sorted by priority from largest to smallest; the highest priority is at items[0].
// insert is O(n) (shifting), remove is O(n). With a heap both become O(log n) (the binary heap part of this chapter).
public class SortedArrayPQ<E> {

	// An item that holds the data together with its priority
	static class Item<T> {
		T data;
		int priority;
		Item(T d, int p) { data = d; priority = p; }
	}

	@SuppressWarnings("unchecked")
	private Item<E>[] items = (Item<E>[]) new Item<?>[10];   // new Item[10] gives a raw type warning
	private int size = 0;

	public boolean isEmpty() {
		return size == 0;
	}

	public void insert(E data, int p) {
		if (size == items.length)
			items = Arrays.copyOf(items, 2 * size);
		int i = size;
		// Stop at equal priority: the one that came first stays ahead (FIFO)
		while (i > 0 && items[i - 1].priority < p) {
			items[i] = items[i - 1];  // shift right
			i--;
		}
		items[i] = new Item<>(data, p);
		size++;
	}

	public E remove() {
		if (isEmpty()) return null;
		E result = items[0].data;
		for (int i = 1; i < size; i++)
			items[i - 1] = items[i];  // shift left
		items[--size] = null;
		return result;
	}

	// Prints the items as data:priority
	public void showQueue() {
		System.out.print("Queue:");
		for (int i = 0; i < size; i++)
			System.out.print(" " + items[i].data + ":" + items[i].priority);
		System.out.println();
	}

	public static void main(String[] args) {
		// The example from the slides
		SortedArrayPQ<String> queue = new SortedArrayPQ<>();
		queue.insert("A", 2);
		queue.insert("B", 5);
		queue.insert("C", 1);
		queue.insert("D", 5);
		queue.showQueue();   // B:5 D:5 A:2 C:1

		// Items leave in priority order: B, D, A, C
		while (!queue.isEmpty()) {
			System.out.print("remove() -> " + queue.remove() + "   ");
			queue.showQueue();
		}
		System.out.println("remove() on an empty queue -> " + queue.remove());
	}
}

/* Expected output:
Queue: B:5 D:5 A:2 C:1
remove() -> B   Queue: D:5 A:2 C:1
remove() -> D   Queue: A:2 C:1
remove() -> A   Queue: C:1
remove() -> C   Queue:
remove() on an empty queue -> null
*/
