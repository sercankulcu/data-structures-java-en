import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

// Traversals with an explicit stack instead of recursion, and level order with a queue
public class BinaryTreeIterative {

    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        TreeNode(int data) {
            this.data = data;
        }
    }

    // Preorder: the right child is pushed first so that the left one stays on top and is processed first (LIFO)
    public void preorderIterative(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode temp = stack.pop();
            System.out.print(temp.data + " ");
            if (temp.right != null)
                stack.push(temp.right); // right first
            if (temp.left != null)
                stack.push(temp.left);  // left on top
        }
    }

    // Inorder: go left as far as you can, then pop, print and move right
    public void inorderIterative(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode temp = root;
        while (!stack.isEmpty() || temp != null) {
            if (temp != null) {
                stack.push(temp);     // to be printed later
                temp = temp.left;
            } else {
                temp = stack.pop();   // everything on its left is done
                System.out.print(temp.data + " ");
                temp = temp.right;
            }
        }
    }

    // Postorder: the top node is not popped right away; first peek at its right child
    public void postorderIterative(TreeNode root) {
        TreeNode current = root;
        Deque<TreeNode> stack = new ArrayDeque<>();
        while (current != null || !stack.isEmpty()) {
            if (current != null) {
                stack.push(current);
                current = current.left;
            } else {
                TreeNode temp = stack.peek().right;
                if (temp == null) {
                    // No right child: both subtrees are done, the node is printed
                    temp = stack.pop();
                    System.out.print(temp.data + " ");
                    // If the node just printed is the right child of the top node, that one is done too
                    while (!stack.isEmpty()
                            && temp == stack.peek().right) {
                        temp = stack.pop();
                        System.out.print(temp.data + " ");
                    }
                } else {
                    current = temp; // the right subtree is traversed first
                }
            }
        }
    }

    // Level order: with a queue (FIFO), level by level, left to right
    public void levelOrder(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode temp = queue.poll();
            System.out.print(temp.data + " ");
            if (temp.left != null)
                queue.add(temp.left);
            if (temp.right != null)
                queue.add(temp.right);
        }
    }

    // Prints the four traversals one below the other
    void printAll(String title, TreeNode root) {
        System.out.println(title);
        System.out.print("  Preorder   : ");
        preorderIterative(root);
        System.out.println();
        System.out.print("  Inorder    : ");
        inorderIterative(root);
        System.out.println();
        System.out.print("  Postorder  : ");
        postorderIterative(root);
        System.out.println();
        System.out.print("  Level order: ");
        levelOrder(root);
        System.out.println();
    }

    public static void main(String[] args) {
        BinaryTreeIterative bt = new BinaryTreeIterative();

        // The perfect tree with 7 nodes from the traversal slides
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        bt.printAll("Tree 1..7:", root);

        // The tree with 6 nodes from the stack trace slides: 3 has only a right child (6)
        TreeNode root2 = new TreeNode(1);
        root2.left = new TreeNode(2);
        root2.right = new TreeNode(3);
        root2.left.left = new TreeNode(4);
        root2.left.right = new TreeNode(5);
        root2.right.right = new TreeNode(6);
        bt.printAll("Tree 1..6:", root2);

        // The tree from the level order slide: 4 -> (3 -> 5), (7 -> right 8)
        TreeNode root3 = new TreeNode(4);
        root3.left = new TreeNode(3);
        root3.right = new TreeNode(7);
        root3.left.left = new TreeNode(5);
        root3.right.right = new TreeNode(8);
        System.out.print("Tree rooted at 4, level order: ");
        bt.levelOrder(root3); // 4 3 7 5 8
        System.out.println();

        // Empty tree: no traversal should fail
        bt.printAll("Empty tree:", null);
    }
}

/* Expected output:
Tree 1..7:
  Preorder   : 1 2 4 5 3 6 7
  Inorder    : 4 2 5 1 6 3 7
  Postorder  : 4 5 2 6 7 3 1
  Level order: 1 2 3 4 5 6 7
Tree 1..6:
  Preorder   : 1 2 4 5 3 6
  Inorder    : 4 2 5 1 3 6
  Postorder  : 4 5 2 6 3 1
  Level order: 1 2 3 4 5 6
Tree rooted at 4, level order: 4 3 7 5 8
Empty tree:
  Preorder   :
  Inorder    :
  Postorder  :
  Level order:
*/
