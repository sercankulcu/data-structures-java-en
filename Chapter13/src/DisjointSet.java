import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class DisjointSet {

    // Quick-Find: id[i] = name of i's set. find O(1), union O(n)
    static class QuickFind {
        private final int[] id;

        QuickFind(int n) {
            id = new int[n];
            for (int i = 0; i < n; i++) id[i] = i; // every element in its own set
        }

        int find(int p) {
            return id[p]; // O(1)
        }

        void union(int p, int q) {
            int pid = id[p], qid = id[q];
            if (pid == qid) return;
            for (int i = 0; i < id.length; i++) // the whole array is scanned: O(n)
                if (id[i] == pid)
                    id[i] = qid;
        }
    }

    // Union by size (no path compression)
    private final int[] parent; // parent[i]: parent of i; a root points to itself
    private final int[] size;   // size[r]: number of elements in the tree of root r

    public DisjointSet(int n) {
        parent = new int[n];
        size = new int[n];
        for (int i = 0; i < n; i++) makeSet(i);
    }

    // i becomes a single-element set
    private void makeSet(int i) {
        parent[i] = i;
        size[i] = 1;
    }

    // Parent links are followed until the root is found
    public int find(int x) {
        while (parent[x] != x)
            x = parent[x];
        return x;
    }

    // The root of the smaller tree is linked to the root of the larger; if equal, the second root to the first
    public void union(int x, int y) {
        int root1 = find(x), root2 = find(y);
        if (root1 == root2) return; // already in the same set
        if (size[root1] < size[root2]) {
            parent[root1] = root2;
            size[root2] += size[root1];
        } else {
            parent[root2] = root1;
            size[root1] += size[root2];
        }
    }

    public static void main(String[] args) {
        // 1) Quick-Find: 6 elements, union(0,1), union(2,3), union(1,3), union(4,3)
        QuickFind qf = new QuickFind(6);
        qf.union(0, 1);
        qf.union(2, 3);
        System.out.println("Quick-Find id: " + Arrays.toString(qf.id)); // [1, 1, 3, 3, 4, 5]
        qf.union(1, 3);
        qf.union(4, 3);
        System.out.println("Quick-Find id: " + Arrays.toString(qf.id)); // [3, 3, 3, 3, 3, 5]
        System.out.println("find(0) == find(4)? " + (qf.find(0) == qf.find(4)));

        // 2) Mapping objects to indices: letter -> index (in a hash table)
        char[] letters = {'E', 'F', 'I', 'D', 'C', 'A', 'J', 'L', 'G', 'K', 'B', 'H'};
        Map<Character, Integer> index = new HashMap<>();
        for (int i = 0; i < letters.length; i++) index.put(letters[i], i); // 'E'->0, 'F'->1, ...

        DisjointSet uf = new DisjointSet(letters.length); // 12 singleton sets
        String[] ops = {"CK", "FE", "AJ", "AB", "CD", "DI", "LF", "CA", "AB", "HG", "HF", "HB"};
        for (String s : ops)
            uf.union(index.get(s.charAt(0)), index.get(s.charAt(1)));

        System.out.println("\nParents after union by size:");
        for (int i = 0; i < letters.length; i++)
            System.out.print(letters[i] + "->" + letters[uf.parent[i]] + " ");
        System.out.println();
        // E->F F->C I->C D->C C->C A->C J->A L->F G->H K->C B->A H->F
        int h = index.get('H'), b = index.get('B');
        System.out.println("Are H and B in the same set? " + (uf.find(h) == uf.find(b))); // true, root C
        System.out.println("Root: " + letters[uf.find(h)] + ", size: " + uf.size[uf.find(h)]); // C, 12
    }
}

/* Expected output:
Quick-Find id: [1, 1, 3, 3, 4, 5]
Quick-Find id: [3, 3, 3, 3, 3, 5]
find(0) == find(4)? true

Parents after union by size:
E->F F->C I->C D->C C->C A->C J->A L->F G->H K->C B->A H->F
Are H and B in the same set? true
Root: C, size: 12
*/
