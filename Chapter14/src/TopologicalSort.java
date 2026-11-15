import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class TopologicalSort {

    // Directed graph: adj.get(u) holds only the targets of the edges leaving u
    private final List<List<Integer>> adj = new ArrayList<>();

    TopologicalSort(int n) {
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
    }

    void addEdge(int u, int v) {
        adj.get(u).add(v);                                    // only u -> v
    }

    // Kahn's algorithm: process vertices with in-degree 0 from a queue. O(n + m)
    static List<Integer> kahn(List<List<Integer>> adj) {
        int n = adj.size();
        int[] indeg = new int[n];                             // in-degrees
        for (List<Integer> l : adj)
            for (int v : l) indeg[v]++;
        Queue<Integer> q = new ArrayDeque<>();
        for (int v = 0; v < n; v++)
            if (indeg[v] == 0) q.add(v);
        List<Integer> result = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            result.add(u);
            for (int v : adj.get(u))
                if (--indeg[v] == 0) q.add(v);                // u -> v counts as removed
        }
        return result;                                        // size < n -> there is a cycle
    }

    // 3-color DFS. color: 0 white, 1 gray (on the path), 2 black (finished)
    boolean hasCycle(int v, int[] color) {
        color[v] = 1;
        for (int u : adj.get(v)) {
            if (color[u] == 1) return true;                   // back edge: a cycle
            if (color[u] == 0 && hasCycle(u, color))
                return true;
        }
        color[v] = 2;
        return false;
    }

    public static void main(String[] args) {
        // Course prerequisite example: if u -> v, u must come before v
        TopologicalSort dag = new TopologicalSort(6);
        int[][] prereqs = {{0, 3}, {1, 3}, {1, 4}, {2, 0}, {2, 4}, {3, 5}, {4, 5}};
        for (int[] e : prereqs) dag.addEdge(e[0], e[1]);
        List<Integer> order = kahn(dag.adj);
        System.out.println("Kahn: " + order + " (size " + order.size() + " = n, no cycle)");  // [1, 2, 0, 4, 3, 5]

        // Directed graph with a cycle: 0 -> 3 -> 4 -> 0
        TopologicalSort g = new TopologicalSort(5);
        int[][] edges = {{0, 1}, {1, 2}, {0, 3}, {3, 2}, {3, 4}, {4, 0}};
        for (int[] e : edges) g.addEdge(e[0], e[1]);
        System.out.println("hasCycle(0): " + g.hasCycle(0, new int[5]));   // true (4 -> 0 is a back edge)
        List<Integer> partial = kahn(g.adj);
        System.out.println("Kahn: " + partial + " (size " + partial.size() + " < 5, no topological order)");
        System.out.println("hasCycle(0) on the DAG: " + dag.hasCycle(0, new int[6]));  // false
    }
}

/* Expected output:
Kahn: [1, 2, 0, 4, 3, 5] (size 6 = n, no cycle)
hasCycle(0): true
Kahn: [] (size 0 < 5, no topological order)
hasCycle(0) on the DAG: false
*/
