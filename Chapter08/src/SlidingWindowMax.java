import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

// Deque application: maximum of a sliding window
// d holds indices; their values decrease from front to rear, so the window maximum sits at the front.
// Each index enters once and leaves at most once: O(n) (brute force is O(n*k)).
public class SlidingWindowMax {

	static int[] windowMax(int[] a, int k) {
		int[] maxes = new int[a.length - k + 1];
		Deque<Integer> d = new ArrayDeque<>(); // indices
		for (int i = 0; i < a.length; i++) {
			if (!d.isEmpty() && d.peekFirst() <= i - k)
				d.pollFirst();        // outside the window
			while (!d.isEmpty() && a[d.peekLast()] <= a[i])
				d.pollLast();         // no longer a candidate
			d.offerLast(i);
			if (i >= k - 1) maxes[i - k + 1] = a[d.peekFirst()];
		}
		return maxes;
	}

	public static void main(String[] args) {
		// Slide 37
		int[] a = {1, 3, -1, -3, 5, 3, 6};
		int k = 3;
		System.out.println("a = " + Arrays.toString(a) + ", k = " + k);
		System.out.println("maxes = " + Arrays.toString(windowMax(a, k)));   // [3, 3, 5, 5, 6]
	}
}

/* Expected output:
a = [1, 3, -1, -3, 5, 3, 6], k = 3
maxes = [3, 3, 5, 5, 6]
*/
