import java.util.ArrayList;
import java.util.List;

public class GraphRepresentations {

    // Adjacency list: for every vertex, the list of its neighbors is kept. Memory O(n + m)
    static class Graph {
        private final int n;                                      // vertices: 0..n-1
        private final List<List<Integer>> adj = new ArrayList<>();

        Graph(int n) {
            this.n = n;
            for (int i = 0; i < n; i++)
                adj.add(new ArrayList<>());                       // an empty list for every vertex
        }

        void addEdge(int u, int v) {
            adj.get(u).add(v);
            adj.get(v).add(u);                                    // omit this line in a directed graph
        }

        int numVertices() { return n; }
        List<Integer> neighbors(int u) { return adj.get(u); }    // O(1)
        int degree(int u) { return adj.get(u).size(); }          // list length = degree
    }

    // Adjacency matrix: an n x n boolean array. Memory O(n^2)
    static class MatrixGraph {
        private final boolean[][] m;

        MatrixGraph(int n) { m = new boolean[n][n]; }             // all cells false

        void addEdge(int u, int v) {
            m[u][v] = true;
            m[v][u] = true;                                       // not in a directed graph
        }

        boolean hasEdge(int u, int v) { return m[u][v]; }         // O(1)
    }

    public static void main(String[] args) {
        int n = 5;
        int[][] E = {{0, 1}, {0, 4}, {1, 2}, {1, 4}, {2, 3}, {3, 4}};

        // 1) Edge list: all edges in one list; "neighbors of u?" needs an O(m) scan
        System.out.print("Edge list: ");
        for (int[] e : E) System.out.print("(" + e[0] + "," + e[1] + ") ");
        System.out.println();

        // 2) Adjacency list: 6 edges -> 12 entries in the lists
        Graph g = new Graph(n);
        for (int[] e : E) g.addEdge(e[0], e[1]);
        System.out.println("Adjacency list:");
        for (int u = 0; u < g.numVertices(); u++)
            System.out.println("  " + u + ": " + g.neighbors(u));
        System.out.println("degree(1) = " + g.degree(1));        // 3

        // 3) Adjacency matrix: 12 of the 25 cells are true
        MatrixGraph mg = new MatrixGraph(n);
        for (int[] e : E) mg.addEdge(e[0], e[1]);
        System.out.println("Adjacency matrix:");
        for (int u = 0; u < n; u++) {
            System.out.print("  ");
            for (int v = 0; v < n; v++)
                System.out.print(mg.hasEdge(u, v) ? "1 " : "0 ");
            System.out.println();
        }
        System.out.println("Is there an edge 2-4? " + mg.hasEdge(2, 4));   // false, O(1)
        System.out.println("Is there an edge 1-4? " + mg.hasEdge(1, 4));   // true
    }
}

/* Expected output:
Edge list: (0,1) (0,4) (1,2) (1,4) (2,3) (3,4)
Adjacency list:
  0: [1, 4]
  1: [0, 2, 4]
  2: [1, 3]
  3: [2, 4]
  4: [0, 1, 3]
degree(1) = 3
Adjacency matrix:
  0 1 0 0 1
  1 0 1 0 1
  0 1 0 1 0
  0 0 1 0 1
  1 1 0 1 0
Is there an edge 2-4? false
Is there an edge 1-4? true
*/
