// Rebuilding a binary tree from its preorder and inorder sequences
// The first element of the preorder sequence is the root; in the inorder sequence the
// elements left of the root form the left subtree and those right of it the right subtree.
public class TreeReconstruction {

    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
        }
    }

    int p = 0; // next root in pre[]

    // Builds the subtree from the nodes in the range in[lo..hi]
    TreeNode build(int[] pre, int[] in, int lo, int hi) {
        if (lo > hi) return null;         // empty range
        TreeNode node = new TreeNode(pre[p++]);
        int m = lo;
        while (in[m] != node.data) m++;   // position of the root in the inorder sequence
        node.left = build(pre, in, lo, m - 1);  // left part
        node.right = build(pre, in, m + 1, hi); // right part
        return node;
    }

    // The tree is printed in postorder to check it
    static void postorder(TreeNode node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.data + " ");
    }

    // Prints the tree in parenthesized form: root(left, right), empty subtree '-'
    static void printStructure(TreeNode node) {
        if (node == null) {
            System.out.print("-");
            return;
        }
        System.out.print(node.data);
        if (node.left == null && node.right == null) return;
        System.out.print("(");
        printStructure(node.left);
        System.out.print(", ");
        printStructure(node.right);
        System.out.print(")");
    }

    public static void main(String[] args) {
        // The example from the slides (values must be distinct)
        int[] pre = {1, 2, 4, 5, 3, 6};
        int[] in  = {4, 2, 5, 1, 3, 6};

        TreeReconstruction builder = new TreeReconstruction();
        TreeNode root = builder.build(pre, in, 0, in.length - 1);

        System.out.print("Rebuilt tree: ");
        printStructure(root);   // 1(2(4, 5), 3(-, 6))
        System.out.println();
        System.out.print("Postorder   : ");
        postorder(root);        // 4 5 2 6 3 1
        System.out.println();
    }
}

/* Expected output:
Rebuilt tree: 1(2(4, 5), 3(-, 6))
Postorder   : 4 5 2 6 3 1
*/
