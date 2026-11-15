import java.util.ArrayDeque;
import java.util.Queue;

// Application: a round robin scheduler
// The process at the front runs for at most "quantum" units; if it is not finished it goes back to the rear of the queue.
public class RoundRobin {

	// Process: its name and remaining running time
	static class Process {
		String name;
		int remaining;
		Process(String name, int remaining) {
			this.name = name;
			this.remaining = remaining;
		}
	}

	static void roundRobin(Queue<Process> q, int quantum) {
		int t = 0;
		while (!q.isEmpty()) {
			Process p = q.poll();
			int run = Math.min(quantum, p.remaining);
			t += run;
			p.remaining -= run;
			if (p.remaining > 0) q.offer(p);                  // not finished: back to the rear
			else System.out.println(p.name + " t=" + t);      // finished: completion time
		}
	}

	public static void main(String[] args) {
		// Slides 38-39: remaining times 5, 3, 2; time quantum q = 2
		Queue<Process> q = new ArrayDeque<>();
		q.offer(new Process("P1", 5));
		q.offer(new Process("P2", 3));
		q.offer(new Process("P3", 2));
		roundRobin(q, 2);   // P3 t=6, P2 t=9, P1 t=10
	}
}

/* Expected output:
P3 t=6
P2 t=9
P1 t=10
*/
