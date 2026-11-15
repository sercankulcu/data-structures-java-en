import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Converting an infix expression to postfix and prefix notation.
 * Operands (letters/digits) go straight to the output, operators and '(' go on the stack.
 * Supported operators: + - * / (all left-associative).
 *
 * Postfix: if the operator on top has HIGHER OR EQUAL precedence, it is popped first
 *          (left-to-right associativity: A-B+C -> AB-C+).
 * Prefix : 1. reverse  2. ( <-> )  3. postfix, but no pop on equal  4. reverse.
 */
public class InfixToPostfixPrefix {

    static int prec(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            default: return 0;   // '('
        }
    }

    static String infixToPostfix(String expr) {
        return convert(expr, true);
    }

    // Step 3 for prefix: no pop on equal precedence
    static String postfixForPrefix(String expr) {
        return convert(expr, false);
    }

    // popOnEqual: should the operator on top also go to the output when its precedence is equal?
    static String convert(String expr, boolean popOnEqual) {
        StringBuilder out = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : expr.toCharArray()) {
            if (Character.isLetterOrDigit(c)) out.append(c);
            else if (c == '(') stack.push(c);
            else if (c == ')') {
                while (stack.peek() != '(')
                    out.append(stack.pop());
                stack.pop();                  // discard '('
            } else {                          // operator
                while (!stack.isEmpty() &&
                       (popOnEqual ? prec(stack.peek()) >= prec(c)
                                   : prec(stack.peek()) > prec(c)))
                    out.append(stack.pop());
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) out.append(stack.pop());
        return out.toString();
    }

    static String rev(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    // Swaps the direction of the parentheses in the reversed expression: ( <-> )
    static String swapParens(String s) {
        char[] ch = s.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == '(') ch[i] = ')';
            else if (ch[i] == ')') ch[i] = '(';
        }
        return new String(ch);
    }

    static String infixToPrefix(String expr) {
        String t = rev(expr);            // 1. reverse
        t = swapParens(t);               // 2. ( <-> )
        String p = postfixForPrefix(t);  // 3. no pop on equal
        return rev(p);                   // 4. reverse
    }

    public static void main(String[] args) {
        String[] examples = { "A*(B+C)/D", "A+B*C-D/E", "(A+B)*(C-D)/E", "A-B+C" };
        for (String s : examples) {
            System.out.println("Infix  : " + s);
            System.out.println("Postfix: " + infixToPostfix(s));
            System.out.println("Prefix : " + infixToPrefix(s));
            System.out.println();
        }
    }
}

/* Expected output:
Infix  : A*(B+C)/D
Postfix: ABC+*D/
Prefix : /*A+BCD

Infix  : A+B*C-D/E
Postfix: ABC*+DE/-
Prefix : -+A*BC/DE

Infix  : (A+B)*(C-D)/E
Postfix: AB+CD-*E/
Prefix : /*+AB-CDE

Infix  : A-B+C
Postfix: AB-C+
Prefix : +-ABC
*/
