import java.util.ArrayList;
import java.util.List;

// General tree: there is no limit on the number of children of a node
// 1) Depth and height with the list-of-children representation
// 2) The first child - next sibling representation (a general tree stored like a binary tree)
public class GeneralTree {

    // List-of-children representation; a parent reference is also kept for depth
    static class GeneralNode {
        String data;
        GeneralNode parent;
        List<GeneralNode> children = new ArrayList<>();

        GeneralNode(String data) {
            this.data = data;
        }

        // Adds a new child and returns it
        GeneralNode addChild(String data) {
            GeneralNode c = new GeneralNode(data);
            c.parent = this;
            children.add(c);
            return c;
        }
    }

    // First child - next sibling representation: again two references in each node
    static class SiblingNode {
        String data;
        SiblingNode firstChild;    // down
        SiblingNode nextSibling;   // right

        SiblingNode(String data) {
            this.data = data;
        }
    }

    static boolean isRoot(GeneralNode p) {
        return p.parent == null;
    }

    // Depth: number of edges from the root to p (we go up)
    static int depth(GeneralNode p) {
        if (isRoot(p)) return 0;
        return 1 + depth(p.parent);
    }

    // Height: number of edges from p to its farthest leaf (we go down)
    static int height(GeneralNode p) {
        int h = 0;
        for (GeneralNode c : p.children)
            h = Math.max(h, 1 + height(c));
        return h;
    }

    // Preorder traversal; the indentation shows the depth of the node
    static void print(GeneralNode p) {
        System.out.println("  ".repeat(depth(p)) + p.data);
        for (GeneralNode c : p.children)
            print(c);
    }

    // Converts the list-of-children representation to the first child - next sibling representation
    static SiblingNode toSiblingForm(GeneralNode p) {
        SiblingNode node = new SiblingNode(p.data);
        SiblingNode prev = null;
        for (GeneralNode c : p.children) {
            SiblingNode next = toSiblingForm(c);
            if (prev == null)
                node.firstChild = next;         // the first child is linked downward
            else
                prev.nextSibling = next;        // the others are chained to the right
            prev = next;
        }
        return node;
    }

    // Preorder in the sibling representation: first the node, then its children, then its siblings
    static void preorder(SiblingNode node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        preorder(node.firstChild);
        preorder(node.nextSibling);
    }

    public static void main(String[] args) {
        // A's children are B and C; B's children are D and E; E's child is G; C's child is F
        GeneralNode a = new GeneralNode("A");
        GeneralNode b = a.addChild("B");
        GeneralNode c = a.addChild("C");
        b.addChild("D");
        GeneralNode e = b.addChild("E");
        c.addChild("F");
        GeneralNode g = e.addChild("G");

        System.out.println("Tree (indentation = depth):");
        print(a);

        System.out.println("depth(G) = " + depth(g));    // 3: G -> E -> B -> A
        System.out.println("height(B) = " + height(b));  // 2: B -> E -> G
        System.out.println("height(A) = " + height(a));  // height of the tree: 3

        System.out.print("First child - next sibling, preorder: ");
        preorder(toSiblingForm(a)); // A B D E G C F
        System.out.println();
    }
}

/* Expected output:
Tree (indentation = depth):
A
  B
    D
    E
      G
  C
    F
depth(G) = 3
height(B) = 2
height(A) = 3
First child - next sibling, preorder: A B D E G C F
*/
