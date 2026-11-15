import java.util.Arrays;

// Heap sort: first build a max-heap from the array, then repeatedly move the largest to the end
public class HeapSort {

	public static void heapSort(int[] a) {
		int n = a.length;
		// 1) build: from the last internal node to the root, O(n)
		for (int k = n / 2 - 1; k >= 0; k--) {
			sink(a, k, n);
		}
		// 2) sort: move the largest to the end, the heap shrinks by one, O(n log n)
		for (int last = n - 1; last > 0; last--) {
			swap(a, 0, last);
			sink(a, 0, last); // heap size = last
		}
	}

	// Down-heap: same as sink in MaxHeap; the array and the heap size are passed as parameters
	static void sink(int[] a, int i, int n) {
		while (2 * i + 1 < n) {
			int j = 2 * i + 1; // j: larger child
			if (j + 1 < n && a[j + 1] > a[j]) j++;
			if (a[i] >= a[j]) return;
			swap(a, i, j);
			i = j;
		}
	}

	static void swap(int[] a, int i, int j) {
		int t = a[i];
		a[i] = a[j];
		a[j] = t;
	}

	public static void main(String[] args) {
		int[][] examples = {
			{4, 1, 3, 2, 16, 9, 10, 14, 8, 7},
			{6, 5, 3, 4, 1, 2},
			{4, 10, 3, 5, 1}
		};
		for (int[] a : examples) {
			System.out.print(Arrays.toString(a) + " -> ");
			heapSort(a);
			System.out.println(Arrays.toString(a));
		}
	}
}

/* Expected output:
[4, 1, 3, 2, 16, 9, 10, 14, 8, 7] -> [1, 2, 3, 4, 7, 8, 9, 10, 14, 16]
[6, 5, 3, 4, 1, 2] -> [1, 2, 3, 4, 5, 6]
[4, 10, 3, 5, 1] -> [1, 3, 4, 5, 10]
*/
