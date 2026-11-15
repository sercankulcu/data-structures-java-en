// Binary tree in linked representation: recursive traversals and tree functions
public class BinaryTreeRecursive {

    // Tree node: data + left and right child references (null if none)
    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data; // left = right = null
        }
    }

    // Preorder: root -> left -> right
    public void preorder(TreeNode root) {
        if (root == null) {
            return; // base case: empty subtree
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // Inorder: left -> root -> right
    public void inorder(TreeNode root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Postorder: left -> right -> root
    public void postorder(TreeNode root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    // Number of nodes
    int size(TreeNode node) {
        if (node == null) return 0;
        return 1 + size(node.left) + size(node.right);
    }

    // Height is a number of edges: empty tree -1, a single node 0
    int height(TreeNode node) {
        if (node == null) return -1;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    // Counts the nodes whose two children are both null
    int countLeaves(TreeNode node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    // An empty subtree returns Integer.MIN_VALUE; it does not spoil the comparison
    public int findMax(TreeNode root) {
        if (root == null) {
            return Integer.MIN_VALUE;
        }
        int result = root.data;
        int left = findMax(root.left);
        int right = findMax(root.right);
        if (left > result)
            result = left;
        if (right > result)
            result = right;
        return result;
    }

    public static void main(String[] args) {
        BinaryTreeRecursive bt = new BinaryTreeRecursive();

        // The small tree from the slides, rooted at 9: 9 -> (2 -> 4), 3
        TreeNode root = new TreeNode(9);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);

        System.out.print("Preorder : ");
        bt.preorder(root);   // 9 2 4 3
        System.out.println();
        System.out.print("Inorder  : ");
        bt.inorder(root);    // 4 2 9 3
        System.out.println();
        System.out.print("Postorder: ");
        bt.postorder(root);  // 4 2 3 9
        System.out.println();

        System.out.println("size = " + bt.size(root));                // 4
        System.out.println("height = " + bt.height(root));            // 2
        System.out.println("countLeaves = " + bt.countLeaves(root));  // 2 (4 and 3)
        System.out.println("Empty tree: size = " + bt.size(null)
                + ", height = " + bt.height(null));

        // Maximum value example: 4 -> (3 -> 5), (7 -> right 8)
        TreeNode root2 = new TreeNode(4);
        root2.left = new TreeNode(3);
        root2.right = new TreeNode(7);
        root2.left.left = new TreeNode(5);
        root2.right.right = new TreeNode(8);
        System.out.println("findMax = " + bt.findMax(root2)); // 8
    }
}

/* Expected output:
Preorder : 9 2 4 3
Inorder  : 4 2 9 3
Postorder: 4 2 3 9
size = 4
height = 2
countLeaves = 2
Empty tree: size = 0, height = -1
findMax = 8
*/
