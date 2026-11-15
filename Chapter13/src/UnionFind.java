import java.util.Arrays;

public class UnionFind {

    private final int[] parent; // parent[i]: parent of i; a root points to itself
    private final int[] rank;   // rank[r]: rank of root r (upper bound on the height)

    // makeSet: every element is the root of its own set, rank 0
    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    // Recursive find + path compression: nodes on the path are linked directly to the root
    public int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    // Find with a loop + path compression (no stack overflow for very large n)
    public int findLoop(int x) {
        int root = x;
        while (parent[root] != root) root = parent[root]; // pass 1: find the root
        while (parent[x] != root) {                       // pass 2: path compression
            int next = parent[x];
            parent[x] = root;
            x = next;
        }
        return root;
    }

    // Union by rank. true if a merge happened; false if already in the same set
    public boolean union(int x, int y) {
        int rx = find(x), ry = find(y);
        if (rx == ry) return false;
        if (rank[rx] < rank[ry]) parent[rx] = ry;       // the shorter tree is linked to the taller
        else if (rank[rx] > rank[ry]) parent[ry] = rx;
        else { parent[rx] = ry; rank[ry]++; }           // equal: rx goes under ry; the rank grows
        return true;
    }

    // Number of connected components with Union-Find: O(n + m * alpha(n))
    static int countComponents(int n, int[][] edges) {
        UnionFind uf = new UnionFind(n);
        int count = n;          // n singleton sets
        for (int[] e : edges)
            if (uf.union(e[0], e[1]))
                count--;        // two components merged
        return count;
    }

    void print() {
        System.out.println("parent = " + Arrays.toString(parent) + ", rank = " + Arrays.toString(rank));
    }

    public static void main(String[] args) {
        // 1) Code trace: 6 elements
        UnionFind uf = new UnionFind(6);
        uf.union(0, 1);  // equal ranks: parent[0] = 1, rank[1] = 1
        uf.union(2, 3);  // parent[2] = 3, rank[3] = 1
        uf.union(0, 2);  // roots 1 and 3, equal: parent[1] = 3, rank[3] = 2
        uf.print();      // parent = [1, 3, 3, 3, 4, 5]
        uf.union(4, 0);  // find(0) compresses the path: parent[0] = 3; parent[4] = 3
        uf.print();      // parent = [3, 3, 3, 3, 3, 5]
        System.out.println("union(1, 4) = " + uf.union(1, 4)); // false: already in the same set

        // 2) Sample problem: union(0,1), union(2,3), union(1,3), union(4,5)
        UnionFind p = new UnionFind(6);
        p.union(0, 1);
        p.union(2, 3);
        p.union(1, 3);
        p.union(4, 5);
        p.print();       // parent = [1, 3, 3, 3, 5, 5]: two sets
        System.out.println("find(0) = " + p.find(0)); // 3

        // 3) Iterative find: chain 4 -> 3 -> 2 -> 1 -> 0
        UnionFind z = new UnionFind(5);
        for (int i = 1; i < 5; i++) z.parent[i] = i - 1; // the result of bad unions
        System.out.println("\nfindLoop(4) = " + z.findLoop(4)); // 0
        z.print();       // parent = [0, 0, 0, 0, 0]

        // 4) Number of connected components: 7 nodes, 5 edges
        int[][] edges = {{0, 1}, {1, 2}, {3, 4}, {0, 2}, {5, 6}};
        System.out.println("\nNumber of components: " + countComponents(7, edges)); // 3
    }
}

/* Expected output:
parent = [1, 3, 3, 3, 4, 5], rank = [0, 1, 0, 2, 0, 0]
parent = [3, 3, 3, 3, 3, 5], rank = [0, 1, 0, 2, 0, 0]
union(1, 4) = false
parent = [1, 3, 3, 3, 5, 5], rank = [0, 1, 0, 2, 0, 1]
find(0) = 3

findLoop(4) = 0
parent = [0, 0, 0, 0, 0], rank = [0, 0, 0, 0, 0]

Number of components: 3
*/
