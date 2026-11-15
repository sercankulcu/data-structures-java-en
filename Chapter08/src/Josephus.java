import java.util.ArrayDeque;
import java.util.Queue;

// Application: the Josephus problem
// In each round the k - 1 people at the front move to the rear and the k-th person is eliminated. O(n*k) queue operations.
public class Josephus {

	static String josephus(Queue<String> q, int k) {
		while (q.size() > 1) {
			for (int i = 1; i < k; i++)
				q.offer(q.poll());      // front to the rear
			String out = q.poll();
			System.out.println(out + " eliminated");
		}
		return q.poll();
	}

	public static void main(String[] args) {
		// Slide 40: n = 5, k = 3
		Queue<String> q = new ArrayDeque<>();
		for (String person : new String[] {"A", "B", "C", "D", "E"})
			q.offer(person);
		System.out.println("Winner: " + josephus(q, 3));   // C, A, E, B are eliminated; D wins

		// Exercise: 1..7, k = 3
		System.out.println();
		Queue<String> q2 = new ArrayDeque<>();
		for (int i = 1; i <= 7; i++)
			q2.offer(String.valueOf(i));
		System.out.println("Winner: " + josephus(q2, 3));  // 3, 6, 2, 7, 5, 1 are eliminated; 4 wins
	}
}

/* Expected output:
C eliminated
A eliminated
E eliminated
B eliminated
Winner: D

3 eliminated
6 eliminated
2 eliminated
7 eliminated
5 eliminated
1 eliminated
Winner: 4
*/
