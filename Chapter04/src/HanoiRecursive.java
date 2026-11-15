// Towers of Hanoi, recursive solution: move n - 1 disks to the spare peg, the largest one to
// the target, then the n - 1 disks from the spare peg to the target. Moves: T(n) = 2 T(n - 1) + 1 = 2^n - 1.
// (The same problem solved with an explicit task stack: Chapter07/src/TowersOfHanoi.java)
public class HanoiRecursive {

	static int moves = 0;

	// from (source), via (spare), to (target); each line is "disk: from -> to"
	static void hanoi(int n, char from, char via, char to) {
		if (n == 1) {
			moves++;
			System.out.println("1: " + from + " -> " + to);
			return;
		}
		hanoi(n - 1, from, to, via);
		moves++;
		System.out.println(n + ": " + from + " -> " + to);
		hanoi(n - 1, via, from, to);
	}

	public static void main(String[] args) {
		hanoi(3, 'A', 'B', 'C');
		System.out.println("Number of moves: " + moves);   // 7 = 2^3 - 1
	}
}

/* Expected output:
1: A -> C
2: A -> B
1: C -> B
3: A -> C
1: B -> A
2: B -> C
1: A -> C
Number of moves: 7
*/
