import java.util.ArrayList;
import java.util.List;

public class Kruskal {

    // Array-based Union-Find (rank + path compression)
    static class UnionFind {
        private final int[] parent, rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int x) {
            if (parent[x] != x) parent[x] = find(parent[x]);
            return parent[x];
        }

        boolean union(int x, int y) {
            int rx = find(x), ry = find(y);
            if (rx == ry) return false; // same set: the edge would close a cycle
            if (rank[rx] < rank[ry]) parent[rx] = ry;
            else if (rank[rx] > rank[ry]) parent[ry] = rx;
            else { parent[rx] = ry; rank[ry]++; }
            return true;
        }
    }

    // An edge is kept as an array {u, v, w}. The returned list: the MST edges
    static List<int[]> kruskal(int n, List<int[]> E) {
        E.sort((a, b) -> Integer.compare(a[2], b[2])); // sort by weight (stable)
        UnionFind uf = new UnionFind(n);
        List<int[]> T = new ArrayList<>();
        for (int[] e : E) {
            if (uf.union(e[0], e[1]))  // no cycle
                T.add(e);
            if (T.size() == n - 1) break;
        }
        return T; // if the graph is not connected: a minimum spanning forest
    }

    static char name(int i) {
        return (char) ('A' + i); // A=0 ... J=9
    }

    // "AE" -> {0, 4, w}
    static int[] edge(String uv, int w) {
        return new int[]{uv.charAt(0) - 'A', uv.charAt(1) - 'A', w};
    }

    public static void main(String[] args) {
        // The graph from the slides: 10 vertices (A..J), 18 edges
        List<int[]> E = new ArrayList<>(List.of(
            edge("AB", 5), edge("AD", 4), edge("AE", 1), edge("BC", 4),
            edge("BD", 2), edge("CH", 4), edge("CI", 1), edge("CJ", 2),
            edge("DE", 2), edge("DF", 5), edge("DG", 11), edge("DH", 2),
            edge("EF", 1), edge("FG", 7), edge("GH", 1), edge("GI", 4),
            edge("HI", 6), edge("IJ", 0)));

        List<int[]> T = kruskal(10, E);
        int total = 0;
        System.out.println("Minimum spanning tree edges:");
        for (int[] e : T) {
            System.out.println(name(e[0]) + "-" + name(e[1]) + " (" + e[2] + ")");
            total += e[2];
        }
        System.out.println("Number of edges: " + T.size() + ", total weight: " + total); // 9, 14
    }
}

/* Expected output:
Minimum spanning tree edges:
I-J (0)
A-E (1)
C-I (1)
E-F (1)
G-H (1)
B-D (2)
D-E (2)
D-H (2)
B-C (4)
Number of edges: 9, total weight: 14
*/
