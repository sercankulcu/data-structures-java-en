import java.util.ArrayDeque;
import java.util.Deque;

/*
 * Reversing a string with a stack: the characters are pushed in order
 * and popped back in reverse order (LIFO). O(n) time, O(n) extra space.
 */
public class StringReverse {

    static String reverse(String str) {
        Deque<Character> stack = new ArrayDeque<>();
        char[] chars = str.toCharArray();
        for (char c : chars)
            stack.push(c);
        for (int i = 0; i < str.length(); i++)
            chars[i] = stack.pop();
        return new String(chars);
    }

    public static void main(String[] args) {
        System.out.println(reverse("ABCD"));
        System.out.println(reverse("Hello World"));
    }
}

/* Expected output:
DCBA
dlroW olleH
*/
