import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Evaluating a postfix expression with a stack.
 * Read left to right: number -> push; operator -> pop two items (right first, then left),
 * push the result. At the end a single item remains on the stack. No parentheses or
 * precedence needed -> O(n).
 * Assumption: single-digit numbers, no spaces, a valid expression; integer division.
 */
public class PostfixEvaluation {

    static int apply(int left, char op, int right) {
        switch (op) {
            case '+': return left + right;
            case '-': return left - right;
            case '*': return left * right;
            case '/': return left / right;   // ArithmeticException if right == 0
            default: throw new IllegalArgumentException("Invalid operator: " + op);
        }
    }

    static int evaluatePostfix(String expr) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (char c : expr.toCharArray()) {
            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int right = stack.pop();    // the first pop is the right operand
                int left = stack.pop();
                stack.push(apply(left, c, right));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        String[] examples = { "412+*3/", "512+4*+3-", "52-" };
        for (String s : examples)
            System.out.println(s + " = " + evaluatePostfix(s));
    }
}

/* Expected output:
412+*3/ = 4
512+4*+3- = 14
52- = 3
*/
