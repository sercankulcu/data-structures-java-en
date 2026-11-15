import java.util.ArrayDeque;
import java.util.Deque;

// Expression tree: internal nodes hold operators, leaves hold operands (numbers)
public class ExpressionTree {

    static class ExprNode {
        char op;          // internal node: '+', '-', '*', '/'
        int value;        // leaf: operand
        ExprNode left;
        ExprNode right;

        // Leaf node
        ExprNode(int value) {
            this.value = value;
        }

        // Internal node: an operator and two subexpressions
        ExprNode(char op, ExprNode left, ExprNode right) {
            this.op = op;
            this.left = left;
            this.right = right;
        }
    }

    // The value is computed in postorder fashion: first the two subtrees, then the operator
    static int evaluate(ExprNode node) {
        if (node.left == null && node.right == null)
            return node.value;           // leaf: operand
        int a = evaluate(node.left);
        int b = evaluate(node.right);
        switch (node.op) {               // internal node: operator
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            default:  return a / b;
        }
    }

    static boolean isLeaf(ExprNode node) {
        return node.left == null && node.right == null;
    }

    // Preorder: prefix notation
    static void preorder(ExprNode node) {
        if (node == null) return;
        System.out.print((isLeaf(node) ? String.valueOf(node.value) : String.valueOf(node.op)) + " ");
        preorder(node.left);
        preorder(node.right);
    }

    // Inorder: infix; every subexpression is parenthesized, otherwise precedence is lost
    static void inorder(ExprNode node) {
        if (node == null) return;
        if (isLeaf(node)) {
            System.out.print(node.value);
            return;
        }
        System.out.print("(");
        inorder(node.left);
        System.out.print(" " + node.op + " ");
        inorder(node.right);
        System.out.print(")");
    }

    // Postorder: postfix notation
    static void postorder(ExprNode node) {
        if (node == null) return;
        postorder(node.left);
        postorder(node.right);
        System.out.print((isLeaf(node) ? String.valueOf(node.value) : String.valueOf(node.op)) + " ");
    }

    // Builds the tree from a space-separated postfix expression (Chapter 7: postfix with a stack)
    static ExprNode buildFromPostfix(String expr) {
        Deque<ExprNode> stack = new ArrayDeque<>();
        for (String token : expr.trim().split("\\s+")) {
            if (token.length() == 1 && "+-*/".indexOf(token.charAt(0)) >= 0) {
                ExprNode right = stack.pop(); // the right operand comes off first
                ExprNode left = stack.pop();
                stack.push(new ExprNode(token.charAt(0), left, right));
            } else {
                stack.push(new ExprNode(Integer.parseInt(token)));
            }
        }
        return stack.pop(); // the single node left on the stack is the root
    }

    static void print(ExprNode root) {
        System.out.print("Preorder (prefix)  : ");
        preorder(root);
        System.out.println();
        System.out.print("Inorder (infix)    : ");
        inorder(root);
        System.out.println();
        System.out.print("Postorder (postfix): ");
        postorder(root);
        System.out.println();
        System.out.println("evaluate = " + evaluate(root));
    }

    public static void main(String[] args) {
        // The tree from the slides: (3 + 4) * (5 - 2)
        ExprNode root = new ExprNode('*',
                new ExprNode('+', new ExprNode(3), new ExprNode(4)),
                new ExprNode('-', new ExprNode(5), new ExprNode(2)));
        print(root); // 7 * 3 = 21

        // The tree can also be built from a postfix expression with a stack; numbers may have several digits
        System.out.println();
        print(buildFromPostfix("12 3 / 4 + 2 *")); // ((12 / 3) + 4) * 2 = 16
    }
}

/* Expected output:
Preorder (prefix)  : * + 3 4 - 5 2
Inorder (infix)    : ((3 + 4) * (5 - 2))
Postorder (postfix): 3 4 + 5 2 - *
evaluate = 21

Preorder (prefix)  : * + / 12 3 4 2
Inorder (infix)    : (((12 / 3) + 4) * 2)
Postorder (postfix): 12 3 / 4 + 2 *
evaluate = 16
*/
