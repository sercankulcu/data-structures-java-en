import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;

public class Dijkstra {

    // Weighted shortest path (weights >= 0). adj.get(u): {v, weight} pairs
    static long[] dijkstra(List<List<int[]>> adj, int s, int[] prev) {
        long[] d = new long[adj.size()];
        Arrays.fill(d, Long.MAX_VALUE);  d[s] = 0;  Arrays.fill(prev, -1);
        PriorityQueue<long[]> pq =                            // {vertex, distance}
            new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.add(new long[]{s, 0});
        while (!pq.isEmpty()) {
            long[] e = pq.poll();  int u = (int) e[0];
            if (e[1] > d[u]) continue;                        // stale entry: skip
            for (int[] k : adj.get(u)) {
                int v = k[0];  long alt = d[u] + k[1];        // relaxation
                if (alt < d[v]) { d[v] = alt; prev[v] = u; pq.add(new long[]{v, alt}); }
            }
        }
        return d;
    }

    // Builds the path by following the prev[] chain from the target back to the source
    static List<Integer> path(int[] prev, int s, int t) {
        LinkedList<Integer> p = new LinkedList<>();
        for (int v = t; v != -1; v = prev[v])
            p.addFirst(v);
        if (p.getFirst() != s) return List.of();              // t is unreachable
        return p;                                             // s ... t
    }

    // Builds an undirected weighted graph with letter names: "AB4" -> edge A-B, weight 4
    static List<List<int[]>> buildGraph(int n, String[] edges) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (String e : edges) {
            int u = e.charAt(0) - 'A', v = e.charAt(1) - 'A';
            int w = Integer.parseInt(e.substring(2));
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});                  // undirected: in both directions
        }
        return adj;
    }

    static void run(List<List<int[]>> adj, int s) {
        int n = adj.size();
        int[] prev = new int[n];
        long[] d = dijkstra(adj, s, prev);
        for (int t = 0; t < n; t++) {
            StringBuilder sb = new StringBuilder();
            for (int v : path(prev, s, t))
                sb.append(sb.length() == 0 ? "" : " -> ").append((char) ('A' + v));
            System.out.println("  " + (char) ('A' + t) + ": d = " + d[t] + "  path: " + sb);
        }
    }

    public static void main(String[] args) {
        // The graph traced step by step (the weighted version of the traversal example)
        String[] g1 = {"AB4", "AF7", "AI3", "BC1", "BE2", "CD7", "CE3",
                       "DG3", "DH5", "EG2", "FG2"};
        System.out.println("dijkstra(A), graph with 9 vertices:");
        run(buildGraph(9, g1), 0);                            // H: 16, A -> B -> E -> G -> D -> H

        // The graph on the "Weighted shortest path" and "Reconstructing the path" slides
        String[] g2 = {"AB4", "AC2", "BC5", "BD10", "CE3", "ED4", "DF11"};
        System.out.println("dijkstra(A), graph with 6 vertices:");
        run(buildGraph(6, g2), 0);                            // F: 20, A -> C -> E -> D -> F
    }
}

/* Expected output:
dijkstra(A), graph with 9 vertices:
  A: d = 0  path: A
  B: d = 4  path: A -> B
  C: d = 5  path: A -> B -> C
  D: d = 11  path: A -> B -> E -> G -> D
  E: d = 6  path: A -> B -> E
  F: d = 7  path: A -> F
  G: d = 8  path: A -> B -> E -> G
  H: d = 16  path: A -> B -> E -> G -> D -> H
  I: d = 3  path: A -> I
dijkstra(A), graph with 6 vertices:
  A: d = 0  path: A
  B: d = 4  path: A -> B
  C: d = 2  path: A -> C
  D: d = 9  path: A -> C -> E -> D
  E: d = 5  path: A -> C -> E
  F: d = 20  path: A -> C -> E -> D -> F
*/
