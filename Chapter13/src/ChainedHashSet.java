import java.util.ArrayList;
import java.util.List;

public class ChainedHashSet {

    private final int m = 7;          // number of buckets
    private final List<List<Integer>> bucket = new ArrayList<>();
    private int n = 0;                // number of elements in the set

    public ChainedHashSet() {
        for (int i = 0; i < m; i++)
            bucket.add(new ArrayList<>()); // every bucket is an empty chain
    }

    // If x is absent, adds it and returns true; otherwise the set is unchanged, false (x >= 0)
    public boolean add(int x) {
        int i = x % m;                       // bucket no.
        for (int y : bucket.get(i))
            if (y == x) return false;        // already there
        bucket.get(i).add(x);
        n++;
        return true;
    }

    // Only x's bucket is scanned; the other buckets are not looked at
    public boolean contains(int x) {
        int i = x % m;
        for (int y : bucket.get(i))
            if (y == x) return true;
        return false;
    }

    public int size() {
        return n;
    }

    public static void main(String[] args) {
        ChainedHashSet s = new ChainedHashSet();
        System.out.println("add(12): " + s.add(12)); // bucket 5
        System.out.println("add(25): " + s.add(25)); // bucket 4
        System.out.println("add(7) : " + s.add(7));  // bucket 0
        System.out.println("add(19): " + s.add(19)); // bucket 5, collision: added to the chain
        System.out.println("add(12): " + s.add(12)); // already there: false
        System.out.println("contains(26): " + s.contains(26)); // bucket 5 is scanned: false
        System.out.println("contains(19): " + s.contains(19)); // true
        System.out.println("n = " + s.size());                 // 4
        for (int i = 0; i < s.m; i++)
            System.out.println("bucket " + i + ": " + s.bucket.get(i));
    }
}

/* Expected output:
add(12): true
add(25): true
add(7) : true
add(19): true
add(12): false
contains(26): false
contains(19): true
n = 4
bucket 0: [7]
bucket 1: []
bucket 2: []
bucket 3: []
bucket 4: [25]
bucket 5: [12, 19]
bucket 6: []
*/
