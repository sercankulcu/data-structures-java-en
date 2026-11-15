import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConnectedComponents {

    private final int n;
    private final List<List<Integer>> adj = new ArrayList<>();

    ConnectedComponents(int n) {
        this.n = n;
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
    }

    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // Writes each vertex's component number, returns the number of components. O(n + m)
    int components(int[] comp) {
        Arrays.fill(comp, -1);                                // -1: not assigned to a component yet
        int count = 0;
        for (int s = 0; s < n; s++)
            if (comp[s] == -1) dfs(s, count++, comp);         // a new component found
        return count;
    }

    // Colors every vertex reachable from v with number c
    void dfs(int v, int c, int[] comp) {
        comp[v] = c;
        for (int u : adj.get(v))
            if (comp[u] == -1) dfs(u, c, comp);
    }

    public static void main(String[] args) {
        ConnectedComponents g = new ConnectedComponents(6);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(3, 4);                                      // 5 is an isolated vertex

        int[] comp = new int[6];
        int count = g.components(comp);
        System.out.println("Number of components: " + count);     // 3
        System.out.println("comp[] = " + Arrays.toString(comp));   // [0, 0, 0, 1, 1, 2]
        System.out.println("Are 1 and 2 connected? " + (comp[1] == comp[2]));  // true, O(1)
        System.out.println("Are 2 and 4 connected? " + (comp[2] == comp[4]));  // false
    }
}

/* Expected output:
Number of components: 3
comp[] = [0, 0, 0, 1, 1, 2]
Are 1 and 2 connected? true
Are 2 and 4 connected? false
*/
