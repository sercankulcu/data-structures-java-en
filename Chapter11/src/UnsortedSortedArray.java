import java.util.Arrays;

// Two simple min-priority queues with an array: unsorted array and sorted array
public class UnsortedSortedArray {

	// Unsorted array: insert O(1), removeMin O(n)
	static class Unsorted {
		int[] a = new int[10];
		int n = 0;

		void insert(int x) {
			a[n] = x;
			n++; // append at the end
		}

		int removeMin() { // requires n > 0
			int minIdx = 0; // index of the minimum
			for (int k = 1; k < n; k++) {
				if (a[k] < a[minIdx]) minIdx = k;
			}
			int min = a[minIdx];
			a[minIdx] = a[n - 1]; // last item fills the gap, no shifting
			n--;
			return min;
		}

		@Override
		public String toString() {
			return Arrays.toString(Arrays.copyOf(a, n));
		}
	}

	// Sorted array (largest to smallest): min always at a[n-1]; insert O(n), removeMin O(1)
	static class Sorted {
		int[] a = new int[10];
		int n = 0;

		void insert(int x) {
			int k = n - 1;
			while (k >= 0 && a[k] < x) { // smaller than x
				a[k + 1] = a[k]; // shift one right
				k--;
			}
			a[k + 1] = x;
			n++;
		}

		int removeMin() { // requires n > 0
			n--;
			return a[n];
		}

		@Override
		public String toString() {
			return Arrays.toString(Arrays.copyOf(a, n));
		}
	}

	public static void main(String[] args) {
		Unsorted s = new Unsorted();
		for (int x : new int[] {5, 9, 3, 7, 4}) {
			s.insert(x);
		}
		System.out.println("Unsorted: " + s);
		System.out.println("removeMin() = " + s.removeMin() + " -> " + s);

		Sorted t = new Sorted();
		for (int x : new int[] {9, 7, 5, 3, 2}) {
			t.insert(x);
		}
		System.out.println("Sorted:   " + t);
		t.insert(4);
		System.out.println("insert(4)     -> " + t);
		System.out.println("removeMin() = " + t.removeMin() + " -> " + t);
	}
}

/* Expected output:
Unsorted: [5, 9, 3, 7, 4]
removeMin() = 3 -> [5, 9, 4, 7]
Sorted:   [9, 7, 5, 3, 2]
insert(4)     -> [9, 7, 5, 4, 3, 2]
removeMin() = 2 -> [9, 7, 5, 4, 3]
*/
