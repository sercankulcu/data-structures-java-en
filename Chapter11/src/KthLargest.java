import java.util.PriorityQueue;

// k-th largest item: keep a min-heap holding at most k items, O(n log k)
public class KthLargest {

	static int kthLargest(int[] a, int k) {
		PriorityQueue<Integer> pq = new PriorityQueue<>(); // min-heap
		for (int x : a) {
			pq.offer(x); // O(log k)
			if (pq.size() > k) pq.poll(); // drop the smallest
		}
		return pq.peek(); // smallest of the k largest
	}

	public static void main(String[] args) {
		int[] a = {5, 1, 9, 3, 7, 6};
		for (int k = 1; k <= 3; k++) {
			System.out.println("kthLargest(a, " + k + ") = " + kthLargest(a, k));
		}
	}
}

/* Expected output:
kthLargest(a, 1) = 9
kthLargest(a, 2) = 7
kthLargest(a, 3) = 6
*/
