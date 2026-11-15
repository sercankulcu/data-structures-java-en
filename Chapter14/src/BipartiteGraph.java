import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class BipartiteGraph {

    private final int n;
    private final List<List<Integer>> adj = new ArrayList<>();

    BipartiteGraph(int n) {
        this.n = n;
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
    }

    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // 2-coloring with BFS: give a neighbor the opposite color; two neighbors of the same color -> not bipartite
    boolean isBipartite() {
        int[] color = new int[n];
        Arrays.fill(color, -1);                               // -1: not colored yet
        Queue<Integer> q = new ArrayDeque<>();
        for (int s = 0; s < n; s++) {                         // in a disconnected graph, for every component
            if (color[s] != -1) continue;
            color[s] = 0;  q.add(s);
            while (!q.isEmpty()) {
                int w = q.poll();
                for (int u : adj.get(w))
                    if (color[u] == -1) {
                        color[u] = 1 - color[w];  q.add(u);
                    } else if (color[u] == color[w]) return false;
            }
        }
        return true;
    }

    // Cycle with k vertices: 0-1-2-...-(k-1)-0
    static BipartiteGraph cycle(int k) {
        BipartiteGraph g = new BipartiteGraph(k);
        for (int i = 0; i < k; i++) g.addEdge(i, (i + 1) % k);
        return g;
    }

    public static void main(String[] args) {
        System.out.println("Is a 6-cycle bipartite?  " + cycle(6).isBipartite());  // true (even cycle)
        System.out.println("Is a triangle bipartite? " + cycle(3).isBipartite()); // false
        System.out.println("Is C5 bipartite?         " + cycle(5).isBipartite());  // false (odd cycle)
    }
}

/* Expected output:
Is a 6-cycle bipartite?  true
Is a triangle bipartite? false
Is C5 bipartite?         false
*/
