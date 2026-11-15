// Array representation of a binary tree (1-based: a[0] is left empty)
// The nodes are placed in the array level by level, left to right.
// For the node at index i: left child 2i, right child 2i + 1, parent i / 2
public class ArrayBinaryTree {

    private final char[] a; // a[1..n] holds the nodes
    private final int n;    // number of nodes

    public ArrayBinaryTree(char[] a, int n) {
        this.a = a;
        this.n = n;
    }

    int left(int i)   { return 2 * i; }
    int right(int i)  { return 2 * i + 1; }
    int parent(int i) { return i / 2; }

    // If a child index exceeds n, that child does not exist
    boolean exists(int i) { return i >= 1 && i <= n; }

    // Prints the path from the node at i up to the root
    void pathToRoot(int i) {
        while (i >= 1) {
            System.out.print(a[i] + " ");
            i = parent(i);
        }
        System.out.println();
    }

    // Preorder traversal: index arithmetic is used instead of references
    void preorder(int i) {
        if (!exists(i)) {
            return;
        }
        System.out.print(a[i] + " ");
        preorder(left(i));
        preorder(right(i));
    }

    void inorder(int i) {
        if (!exists(i)) {
            return;
        }
        inorder(left(i));
        System.out.print(a[i] + " ");
        inorder(right(i));
    }

    void postorder(int i) {
        if (!exists(i)) {
            return;
        }
        postorder(left(i));
        postorder(right(i));
        System.out.print(a[i] + " ");
    }

    // Level order: the array itself is already in level order
    void levelOrder() {
        for (int i = 1; i <= n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    // Prints the children of a node; if it has none, says that it is a leaf
    void printChildren(int i) {
        System.out.print(a[i] + " (i = " + i + "): ");
        if (!exists(left(i))) {
            System.out.println("no children (leaf), because 2i = " + left(i) + " > n = " + n);
            return;
        }
        System.out.print("left = " + a[left(i)]);
        if (exists(right(i))) {
            System.out.print(", right = " + a[right(i)]);
        }
        System.out.println(", parent = " + (i == 1 ? "none (root)" : String.valueOf(a[parent(i)])));
    }

    public static void main(String[] args) {
        // The complete binary tree from the slides: A B C D E F G H I (a[0] is not used)
        char[] a = {' ', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I'};
        ArrayBinaryTree tree = new ArrayBinaryTree(a, 9);

        System.out.println("left(2) = " + tree.left(2) + " -> " + a[tree.left(2)]);
        System.out.println("right(2) = " + tree.right(2) + " -> " + a[tree.right(2)]);
        System.out.println("parent(2) = " + tree.parent(2) + " -> " + a[tree.parent(2)]);
        tree.printChildren(4); // D: its children are H and I
        tree.printChildren(5); // E: 10 and 11 > 9, a leaf

        System.out.print("Path from I to the root: ");
        tree.pathToRoot(9);

        System.out.print("Preorder  : ");
        tree.preorder(1);
        System.out.println();
        System.out.print("Inorder   : ");
        tree.inorder(1);
        System.out.println();
        System.out.print("Postorder : ");
        tree.postorder(1);
        System.out.println();
        System.out.print("Level order: ");
        tree.levelOrder();
    }
}

/* Expected output:
left(2) = 4 -> D
right(2) = 5 -> E
parent(2) = 1 -> A
D (i = 4): left = H, right = I, parent = B
E (i = 5): no children (leaf), because 2i = 10 > n = 9
Path from I to the root: I D B A
Preorder  : A B D H I E C F G
Inorder   : H D I B E A F C G
Postorder : H I D E B F G C A
Level order: A B C D E F G H I
*/
