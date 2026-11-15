import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class GraphTraversal {

    private final int n;                                      // vertices: 0..n-1
    private final List<List<Integer>> adj = new ArrayList<>();

    GraphTraversal(int n) {
        this.n = n;
        for (int i = 0; i < n; i++)
            adj.add(new ArrayList<>());
    }

    // Undirected edge: added to both lists
    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // Turns a vertex number into a letter (A=0, B=1, ..., I=8)
    static char name(int v) { return (char) ('A' + v); }

    // Breadth-first search: a queue (FIFO), level by level
    void bfs(int s) {
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        visited[s] = true;  q.add(s);                         // mark when entering the queue
        while (!q.isEmpty()) {
            int w = q.poll();
            System.out.print(name(w) + " ");
            for (int u : adj.get(w))
                if (!visited[u]) {
                    visited[u] = true;                        // the same vertex never enters the queue twice
                    q.add(u);
                }
        }
        System.out.println();
    }

    // Depth-first search (recursive): the call stack plays the role of the stack
    void dfs(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print(name(v) + " ");
        for (int u : adj.get(v))
            if (!visited[u])
                dfs(u, visited);
    }

    // Depth-first search (with an explicit stack): top of the stack = the vertex we are at
    void dfsStack(int s) {
        boolean[] visited = new boolean[n];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(s);  visited[s] = true;
        System.out.print(name(s) + " ");
        while (!stack.isEmpty()) {
            int v = stack.peek();
            Integer next = null;
            for (int u : adj.get(v))
                if (!visited[u]) { next = u; break; }         // first unvisited neighbor
            if (next == null) stack.pop();                    // dead end: back up
            else {
                visited[next] = true;
                System.out.print(name(next) + " ");
                stack.push(next);
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // The sample graph from the slides (neighbors are added in alphabetical order)
        GraphTraversal g = new GraphTraversal(9);
        String[] edges = {"AB", "AF", "AI", "BC", "BE", "CD", "CE", "DG", "DH", "EG", "FG"};
        for (String e : edges)
            g.addEdge(e.charAt(0) - 'A', e.charAt(1) - 'A');

        System.out.print("bfs(A):      ");
        g.bfs(0);                                             // A B F I C E G D H
        System.out.print("dfs(A):      ");
        g.dfs(0, new boolean[9]);                             // A B C D G E F H I
        System.out.println();
        System.out.print("dfsStack(A): ");
        g.dfsStack(0);                                        // the same order as the recursive version

        // Sample problem: start from H
        System.out.print("bfs(H):      ");
        g.bfs(7);                                             // H D C G B E F A I
        System.out.print("dfs(H):      ");
        g.dfs(7, new boolean[9]);                             // H D C B A F G E I
        System.out.println();
    }
}

/* Expected output:
bfs(A):      A B F I C E G D H
dfs(A):      A B C D G E F H I
dfsStack(A): A B C D G E F H I
bfs(H):      H D C G B E F A I
dfs(H):      H D C B A F G E I
*/
