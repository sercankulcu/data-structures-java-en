import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetOperations {

    // Finds the first repeated element: add returns false if it is already there. O(n)
    static int firstRepeat(int[] a) {
        Set<Integer> seen = new HashSet<>();
        for (int x : a) {
            if (!seen.add(x))    // not added?
                return x;        // already there: a repeat
        }
        return -1;               // no repeats
    }

    public static void main(String[] args) {
        // 1) Set algebra with java.util.Set
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(List.of(3, 4, 5, 6, 7));

        // addAll, retainAll, removeAll modify the set in place; copy first to keep a
        Set<Integer> uni = new HashSet<>(a);
        uni.addAll(b);     // union
        Set<Integer> both = new HashSet<>(a);
        both.retainAll(b); // intersection
        Set<Integer> diff = new HashSet<>(a);
        diff.removeAll(b); // difference A - B

        System.out.println("A = " + a + ", B = " + b);
        System.out.println("Union A U B        : " + uni);   // [1..7]
        System.out.println("Intersection A n B : " + both);  // [3, 4, 5]
        System.out.println("Difference A - B   : " + diff);  // [1, 2]
        System.out.println("Is B a subset of A? " + a.containsAll(b));                   // false
        System.out.println("Is {3, 4} a subset of A? " + a.containsAll(Set.of(3, 4)));   // true
        System.out.println("add(3) a second time: " + a.add(3)); // false, the set does not change

        // 2) First repeat with a HashSet
        int[] arr = {4, 7, 2, 7, 4};
        System.out.println("\nFirst repeated element: " + firstRepeat(arr)); // 7

        // 3) Iteration order of three Set implementations
        Set<String> hash = new HashSet<>();
        Set<String> linked = new LinkedHashSet<>();
        Set<String> tree = new TreeSet<>();
        for (String s : List.of("lemon", "peach", "fig", "lemon")) {
            hash.add(s);
            linked.add(s);
            tree.add(s);
        }
        System.out.println("\nHashSet       : " + hash);   // depends on the hash code
        System.out.println("LinkedHashSet : " + linked);   // insertion order
        System.out.println("TreeSet       : " + tree);     // alphabetical

        // 4) Tree-based (sorted) set: extra TreeSet operations
        TreeSet<Integer> s = new TreeSet<>(List.of(20, 10, 30, 5, 15, 25, 40));
        System.out.println("\nS = " + s);
        System.out.println("first / last : " + s.first() + " / " + s.last()); // 5 / 40
        System.out.println("floor(17)    : " + s.floor(17));   // largest <= 17: 15
        System.out.println("ceiling(17)  : " + s.ceiling(17)); // smallest >= 17: 20
        System.out.println("subSet(10,30): " + s.subSet(10, 30)); // [10, 15, 20, 25]
    }
}

/* Expected output:
A = [1, 2, 3, 4, 5], B = [3, 4, 5, 6, 7]
Union A U B        : [1, 2, 3, 4, 5, 6, 7]
Intersection A n B : [3, 4, 5]
Difference A - B   : [1, 2]
Is B a subset of A? false
Is {3, 4} a subset of A? true
add(3) a second time: false

First repeated element: 7

HashSet       : [lemon, fig, peach]
LinkedHashSet : [lemon, peach, fig]
TreeSet       : [fig, lemon, peach]

S = [5, 10, 15, 20, 25, 30, 40]
first / last : 5 / 40
floor(17)    : 15
ceiling(17)  : 20
subSet(10,30): [10, 15, 20, 25]
*/
