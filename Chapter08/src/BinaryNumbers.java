import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

// Application: binary numbers from 1 to n with a queue
// The two successors of x are x + "0" and x + "1"; the queue produces the numbers in increasing order (level by level).
public class BinaryNumbers {

	static String[] generateBinary(int n) {
		String[] result = new String[n];
		Queue<String> q = new LinkedList<>();
		q.offer("1");
		for (int i = 0; i < n; i++) {
			result[i] = q.poll();        // the smallest number, at the front
			q.offer(result[i] + "0");
			q.offer(result[i] + "1");
		}
		return result;
	}

	public static void main(String[] args) {
		// Slides 42-43
		System.out.println("n = 3: " + Arrays.toString(generateBinary(3)));   // [1, 10, 11]
		System.out.println("n = 4: " + Arrays.toString(generateBinary(4)));   // [1, 10, 11, 100]
		System.out.println("n = 5: " + Arrays.toString(generateBinary(5)));   // [1, 10, 11, 100, 101]
	}
}

/* Expected output:
n = 3: [1, 10, 11]
n = 4: [1, 10, 11, 100]
n = 5: [1, 10, 11, 100, 101]
*/
