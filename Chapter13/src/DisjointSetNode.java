import java.util.ArrayList;
import java.util.List;

public class DisjointSetNode {

    // Node class representing an element of a disjoint set
    static class SetNode {
        int data;          // value of the node
        int rank;          // rank (upper bound on the height)
        SetNode parent;    // parent node; a root points to itself

        SetNode(int data) {
            this.data = data;
            this.parent = this; // makeSet: a single-element set
            this.rank = 0;
        }
    }

    // Finds the root of the node and compresses the path
    static SetNode find(SetNode node) {
        if (node != node.parent)
            node.parent = find(node.parent); // compression
        return node.parent;
    }

    // Union by rank
    static void union(SetNode x, SetNode y) {
        SetNode rootX = find(x);
        SetNode rootY = find(y);
        if (rootX == rootY) return; // already in the same set
        if (rootX.rank < rootY.rank) {
            rootX.parent = rootY;
        } else if (rootX.rank > rootY.rank) {
            rootY.parent = rootX;
        } else { // equal: rootX goes under rootY; the rank grows
            rootX.parent = rootY;
            rootY.rank++;
        }
    }

    // Prints the root of every node
    static void printRoots(List<SetNode> nodes) {
        for (SetNode node : nodes)
            System.out.print(node.data + "->" + find(node).data + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        List<SetNode> d = new ArrayList<>();
        for (int i = 0; i < 6; i++)
            d.add(new SetNode(i)); // 6 singleton sets

        union(d.get(0), d.get(1)); // root 1, rank 1
        union(d.get(2), d.get(3)); // root 3, rank 1
        union(d.get(0), d.get(2)); // equal ranks: 1 -> 3, rank[3] = 2
        union(d.get(4), d.get(0)); // 4 -> 3
        printRoots(d);             // 0..4 -> 3, 5 -> 5
        System.out.println("Are 0 and 4 in the same set? " + (find(d.get(0)) == find(d.get(4)))); // true
        System.out.println("Are 0 and 5 in the same set? " + (find(d.get(0)) == find(d.get(5)))); // false
        System.out.println("Rank of the root: " + find(d.get(0)).rank); // 2
    }
}

/* Expected output:
0->3 1->3 2->3 3->3 4->3 5->5
Are 0 and 4 in the same set? true
Are 0 and 5 in the same set? false
Rank of the root: 2
*/
