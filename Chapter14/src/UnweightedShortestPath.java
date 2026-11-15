import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class UnweightedShortestPath {

    // Graph: vertex -> adjacency list (vertices numbered starting from 1)
    static Map<Integer, List<Integer>> graph = new HashMap<>();

    // Single-source shortest path with BFS: distance = number of edges. O(n + m)
    static Map<Integer, Integer> shortestPath(int s) {
        final int INF = Integer.MAX_VALUE;                    // infinity = "not visited"
        Map<Integer, Integer> dist = new HashMap<>();
        for (int v : graph.keySet())
            dist.put(v, INF);
        dist.put(s, 0);
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);
        while (!q.isEmpty()) {
            int w = q.poll();
            for (int u : graph.get(w))
                if (dist.get(u) == INF) {                     // the first distance found is the shortest
                    dist.put(u, dist.get(w) + 1);
                    q.offer(u);
                }
        }
        return dist;
    }

    public static void main(String[] args) {
        // The undirected graph from the slides (every edge is in both lists)
        graph.put(1, List.of(2, 3, 4));
        graph.put(2, List.of(1, 5));
        graph.put(3, List.of(1, 8));
        graph.put(4, List.of(1, 6));
        graph.put(5, List.of(2, 8));
        graph.put(6, List.of(4, 7));
        graph.put(7, List.of(6, 8));
        graph.put(8, List.of(3, 5, 7));

        int s = 1;
        Map<Integer, Integer> dist = shortestPath(s);
        // Expected: 1:0  2:1  3:1  4:1  5:2  6:2  7:3  8:2
        for (int v = 1; v <= 8; v++)
            System.out.println("Distance from vertex " + v + " to " + s + ": " + dist.get(v));
    }
}

/* Expected output:
Distance from vertex 1 to 1: 0
Distance from vertex 2 to 1: 1
Distance from vertex 3 to 1: 1
Distance from vertex 4 to 1: 1
Distance from vertex 5 to 1: 2
Distance from vertex 6 to 1: 2
Distance from vertex 7 to 1: 3
Distance from vertex 8 to 1: 2
*/
