package performance;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;

// ArrayList, LinkedList and CopyOnWriteArrayList: the time of the same operation.
// Each cell is first run WARMUP times without measuring (so JIT compilation finishes),
// then the best of REPEAT measurements is taken. The numbers depend on the machine;
// what matters is not the absolute time but the factor between the classes.
public class ListPerformance {

	static final int N = 20_000;
	static final int WARMUP = 5;    // unmeasured rounds to warm up the JIT compiler
	static final int REPEAT = 5;    // measured rounds; the best one is taken (less noise)
	static long sink;               // results are written here so the JIT cannot remove the loop

	interface Operation {
		void run(List<Integer> list, int n);
	}

	static void addLast(List<Integer> l, int n) {
		for (int i = 0; i < n; i++) l.add(i);
	}

	static void addFirst(List<Integer> l, int n) {
		for (int i = 0; i < n; i++) l.add(0, i);
	}

	static void indexedTraversal(List<Integer> l, int n) {
		long t = 0;
		for (int i = 0; i < l.size(); i++) t += l.get(i);
		sink += t;
	}

	static void iteratorTraversal(List<Integer> l, int n) {
		long t = 0;
		for (int x : l) t += x;
		sink += t;
	}

	// filled = false for operations that start with an empty list (insertion)
	static double measure(Supplier<List<Integer>> factory, Operation op, int n, boolean filled) {
		long best = Long.MAX_VALUE;
		for (int round = 0; round < WARMUP + REPEAT; round++) {
			List<Integer> list = factory.get();
			if (filled) {
				List<Integer> temp = new ArrayList<>(n);
				addLast(temp, n);
				list.addAll(temp);   // setup time is not measured
			}
			long start = System.nanoTime();
			op.run(list, n);
			long elapsed = System.nanoTime() - start;
			if (round >= WARMUP)
				best = Math.min(best, elapsed);
		}
		return best / 1e6;
	}

	// Prints the times of the three classes for one operation on a single line (ms)
	static void row(String name, Operation op, boolean filled) {
		double a = measure(ArrayList::new, op, N, filled);
		double l = measure(LinkedList::new, op, N, filled);
		double c = measure(CopyOnWriteArrayList::new, op, N, filled);
		System.out.printf(Locale.ROOT, "%-22s %10.2f %11.2f %11.2f%n", name, a, l, c);
	}

	public static void main(String[] args) {
		System.out.println("n = " + N + " elements, time (ms), best of " + REPEAT + " measurements (after "
				+ WARMUP + " warmup rounds)");
		System.out.printf("%-22s %10s %11s %11s%n", "Operation", "ArrayList", "LinkedList", "COWList");
		row("n x add(e) (end)", ListPerformance::addLast, false);
		row("n x add(0, e) (front)", ListPerformance::addFirst, false);
		row("for + get(i)", ListPerformance::indexedTraversal, true);
		row("for-each (iterator)", ListPerformance::iteratorTraversal, true);
		System.out.println("Expected: ArrayList is fast at get and at adding to the end; LinkedList");
		System.out.println("is fast at adding to the front but O(n^2) in a get(i) loop; CopyOnWriteArrayList");
		System.out.println("copies the array on every write and reads as fast as ArrayList.");
		if (sink == 42) System.out.println();   // so that the sink variable is used
	}
}

/* Note: the output of this program varies on every run (it measures time); below is
   a sample run. */
/* Expected output:
n = 20000 elements, time (ms), best of 5 measurements (after 5 warmup rounds)
Operation               ArrayList  LinkedList     COWList
n x add(e) (end)             0.28        0.32       83.36
n x add(0, e) (front)       17.11        0.09      100.18
for + get(i)                 0.11      176.71        0.13
for-each (iterator)          0.11        0.22        0.25
Expected: ArrayList is fast at get and at adding to the end; LinkedList
is fast at adding to the front but O(n^2) in a get(i) loop; CopyOnWriteArrayList
copies the array on every write and reads as fast as ArrayList.
*/
