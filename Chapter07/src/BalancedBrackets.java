import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Bracket matching: the string consists only of the characters ( ) [ ] { }.
 * Unmatched opening brackets are kept on a stack; the last one opened must close first (LIFO).
 * Each character is processed once -> O(n).
 */
public class BalancedBrackets {

    static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;   // extra closing bracket
                char open = stack.pop();
                if (!matches(open, c)) return false; // wrong type or order
            }
        }
        return stack.isEmpty();                      // any bracket left unclosed?
    }

    static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
            || (open == '[' && close == ']')
            || (open == '{' && close == '}');
    }

    public static void main(String[] args) {
        String[] examples = { "{{[]}()}[]", "{[()]}", "([)]", "(()", "())", "{[()()]}", "{[(])}" };
        for (String s : examples)
            System.out.println(s + " -> " + (isBalanced(s) ? "balanced" : "not balanced"));
    }
}

/* Expected output:
{{[]}()}[] -> balanced
{[()]} -> balanced
([)] -> not balanced
(() -> not balanced
()) -> not balanced
{[()()]} -> balanced
{[(])} -> not balanced
*/
