import java.util.ArrayList;
import java.util.List;

// Backtracking: make a choice at each step, go on recursively, undo the choice on the way back.
public class Backtracking {

	// Two choices for each element (take / skip): 2^n subsets
	static void subsets(int[] a, int i, List<Integer> s) {
		if (i == a.length) {              // base case
			System.out.print(s + " "); return;
		}
		s.add(a[i]);                      // take a[i]
		subsets(a, i + 1, s);
		s.remove(s.size() - 1);           // undo
		subsets(a, i + 1, s);             // try without a[i]
	}

	// Each level picks one of the remaining letters: n! permutations
	static void perm(char[] ch, boolean[] used, StringBuilder s) {
		if (s.length() == ch.length) { // base case
			System.out.print(s + " "); return;
		}
		for (int k = 0; k < ch.length; k++) {
			if (used[k]) continue;       // letter already used
			used[k] = true; s.append(ch[k]); // choose
			perm(ch, used, s);
			used[k] = false;             // undo
			s.deleteCharAt(s.length() - 1);
		}
	}

	public static void main(String[] args) {
		subsets(new int[]{1, 2, 3}, 0, new ArrayList<>());
		System.out.println();   // [1, 2, 3] [1, 2] [1, 3] [1] [2, 3] [2] [3] []

		char[] ch = {'A', 'B', 'C'};
		perm(ch, new boolean[ch.length], new StringBuilder());
		System.out.println();   // ABC ACB BAC BCA CAB CBA
	}
}

/* Expected output:
[1, 2, 3] [1, 2] [1, 3] [1] [2, 3] [2] [3] []
ABC ACB BAC BCA CAB CBA
*/
