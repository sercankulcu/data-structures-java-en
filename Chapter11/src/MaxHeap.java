import java.util.Arrays;

// Array-based binary max-heap: root at heap[0], children at 2i+1 and 2i+2, parent at (i-1)/2
public final class MaxHeap {
	private int[] heap = new int[4]; // initial capacity 4
	private int n = 0; // number of items

	public MaxHeap() {
	}

	// Builds a heap bottom-up from a given array: O(n)
	public MaxHeap(int[] a) {
		heap = Arrays.copyOf(a, Math.max(4, a.length));
		n = a.length;
		buildHeap();
	}

	public int size() {
		return n;
	}

	public boolean isEmpty() {
		return n == 0;
	}

	// Looks at the largest item without removing it: O(1)
	public int max() {
		if (n == 0) throw new IllegalStateException("Heap is empty");
		return heap[0];
	}

	// Puts the item in the first free position (heap[n]), then sifts it up: O(log n)
	public void insert(int x) {
		if (n == heap.length) resize(2 * heap.length);
		heap[n] = x;
		n++;
		swim(n - 1);
	}

	// Removes the root: the last item moves to the root, then sifts down: O(log n)
	public int removeMax() {
		if (n == 0) throw new IllegalStateException("Heap is empty");
		int max = heap[0];
		swap(0, n - 1);
		n--; // the last item is at the root, max is outside the heap
		sink(0);
		return max;
	}

	// Adaptable priority queue: changes the key at index i
	public void changeKey(int i, int key) {
		int old = heap[i];
		heap[i] = key;
		if (key > old) swim(i); // increased: up
		else sink(i); // decreased: down
	}

	// Sinks every node from the last internal node (n/2 - 1) to the root
	public void buildHeap() {
		for (int k = n / 2 - 1; k >= 0; k--) {
			sink(k);
		}
	}

	// Up-heap (sift up): the item moves up while it is larger than its parent
	private void swim(int i) {
		while (i > 0) {
			int parent = (i - 1) / 2;
			if (heap[parent] >= heap[i]) return;
			swap(i, parent);
			i = parent;
		}
	}

	// Down-heap (sift down): the item moves down by swapping with its larger child
	private void sink(int i) {
		while (2 * i + 1 < n) { // left child exists?
			int j = 2 * i + 1; // j: larger child
			if (j + 1 < n && heap[j + 1] > heap[j]) j++;
			if (heap[i] >= heap[j]) return;
			swap(i, j);
			i = j; // down one level
		}
	}

	// Copies into a new array when the array is full (amortized O(1))
	private void resize(int capacity) {
		int[] newArr = new int[capacity];
		for (int k = 0; k < n; k++) {
			newArr[k] = heap[k];
		}
		heap = newArr;
	}

	private void swap(int a, int b) {
		int t = heap[a];
		heap[a] = heap[b];
		heap[b] = t;
	}

	// Is the given array a max-heap? Every node is compared with its parent: O(n)
	public static boolean isHeap(int[] a) {
		for (int i = 1; i < a.length; i++) {
			int p = (i - 1) / 2; // parent
			if (a[p] < a[i]) return false;
		}
		return true;
	}

	@Override
	public String toString() {
		return Arrays.toString(Arrays.copyOf(heap, n));
	}

	public static void main(String[] args) {
		// Successive inserts into an empty heap; the 5th insert grows the capacity from 4 to 8
		MaxHeap h = new MaxHeap();
		for (int x : new int[] {4, 5, 2, 6, 1, 3}) {
			h.insert(x);
		}
		System.out.println("4, 5, 2, 6, 1, 3 inserted: " + h);

		// insert(10), insert(8) and two removeMax() calls in a row
		h = new MaxHeap(new int[] {9, 3, 6, 2, 1, 5, 4});
		h.insert(10);
		h.insert(8);
		System.out.println("insert(10), insert(8): " + h);
		System.out.println("removeMax() = " + h.removeMax() + "  -> " + h);
		System.out.println("removeMax() = " + h.removeMax() + "  -> " + h);

		// Changing a key: first an increase (up), then a decrease (down)
		h = new MaxHeap(new int[] {9, 3, 6, 2, 1, 5, 4});
		h.changeKey(4, 8);
		System.out.println("changeKey(4, 8):       " + h);
		h.changeKey(0, 1);
		System.out.println("changeKey(0, 1):       " + h);

		// Bottom-up heap construction
		int[] a = {4, 1, 3, 2, 16, 9, 10, 14, 8, 7};
		System.out.println("buildHeap" + Arrays.toString(a) + " -> " + new MaxHeap(a));

		// isHeap check
		System.out.println("isHeap([10, 8, 9, 3, 5, 7, 4, 6]) = "
				+ isHeap(new int[] {10, 8, 9, 3, 5, 7, 4, 6}));
		System.out.println("isHeap([10, 8, 9, 3, 5, 7]) = " + isHeap(new int[] {10, 8, 9, 3, 5, 7}));
	}
}

/* Expected output:
4, 5, 2, 6, 1, 3 inserted: [6, 5, 3, 4, 1, 2]
insert(10), insert(8): [10, 9, 6, 8, 1, 5, 4, 2, 3]
removeMax() = 10  -> [9, 8, 6, 3, 1, 5, 4, 2]
removeMax() = 9  -> [8, 3, 6, 2, 1, 5, 4]
changeKey(4, 8):       [9, 8, 6, 2, 3, 5, 4]
changeKey(0, 1):       [8, 3, 6, 2, 1, 5, 4]
buildHeap[4, 1, 3, 2, 16, 9, 10, 14, 8, 7] -> [16, 14, 10, 8, 7, 9, 3, 2, 4, 1]
isHeap([10, 8, 9, 3, 5, 7, 4, 6]) = false
isHeap([10, 8, 9, 3, 5, 7]) = true
*/
