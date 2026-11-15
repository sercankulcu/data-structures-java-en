import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class Prim {

    // Lazy Prim: the tree grows from a single vertex; at each step the lightest edge leaving the tree is added.
    // adj.get(u): {v, weight} pairs. The returned list: the MST edges {u, v, w}.
    // An edge is queued only from the endpoint that enters the tree first: at most m entries, O(m log m).
    static List<int[]> prim(List<List<int[]>> adj, int s) {
        int n = adj.size();
        boolean[] inTree = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2]));  // {u, v, w}
        List<int[]> T = new ArrayList<>();
        inTree[s] = true;
        for (int[] e : adj.get(s)) pq.add(new int[]{s, e[0], e[1]});
        while (!pq.isEmpty() && T.size() < n - 1) {
            int[] e = pq.poll();               // lightest candidate
            if (inTree[e[1]]) continue;        // stale: would close a cycle
            inTree[e[1]] = true;
            T.add(e);
            for (int[] f : adj.get(e[1]))
                if (!inTree[f[0]]) pq.add(new int[]{e[1], f[0], f[1]});
        }
        return T; // if the graph is not connected: only the spanning tree of s's component
    }

    static char name(int i) {
        return (char) ('A' + i); // A=0 ... J=9
    }

    // Undirected edge: added to both lists
    static void edge(List<List<int[]>> adj, String uv, int w) {
        int u = uv.charAt(0) - 'A', v = uv.charAt(1) - 'A';
        adj.get(u).add(new int[]{v, w});
        adj.get(v).add(new int[]{u, w});
    }

    static void print(List<int[]> T) {
        int total = 0;
        for (int[] e : T) {
            System.out.println(name(e[0]) + "-" + name(e[1]) + " (" + e[2] + ")");
            total += e[2];
        }
        System.out.println("Number of edges: " + T.size() + ", total weight: " + total);
    }

    public static void main(String[] args) {
        // The same graph as in Kruskal.java: 10 vertices (A..J), 18 edges
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < 10; i++) adj.add(new ArrayList<>());
        String[] uv = {"AB", "AD", "AE", "BC", "BD", "CH", "CI", "CJ", "DE",
                       "DF", "DG", "DH", "EF", "FG", "GH", "GI", "HI", "IJ"};
        int[] w =     { 5,    4,    1,    4,    2,    4,    1,    2,    2,
                        5,    11,   2,    1,    7,    1,    4,    6,    0};
        for (int i = 0; i < uv.length; i++) edge(adj, uv[i], w[i]);

        System.out.println("Prim starting from A:");
        print(prim(adj, 0));   // 9 edges, total 14 (the same total as Kruskal)

        System.out.println("Prim starting from J:");
        print(prim(adj, 9));   // J-I, I-C, then an edge of weight 4; the total is 14 again
        // C-B and C-H have equal weight (4); which comes out first is decided by the
        // internal order of the PriorityQueue. With equal weights the MST may not be unique; the total is always the same.
    }
}

/* Expected output:
Prim starting from A:
A-E (1)
E-F (1)
E-D (2)
D-B (2)
D-H (2)
H-G (1)
G-I (4)
I-J (0)
I-C (1)
Number of edges: 9, total weight: 14
Prim starting from J:
J-I (0)
I-C (1)
C-H (4)
H-G (1)
H-D (2)
D-B (2)
D-E (2)
E-A (1)
E-F (1)
Number of edges: 9, total weight: 14
*/
