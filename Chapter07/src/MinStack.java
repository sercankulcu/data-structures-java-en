import java.util.ArrayDeque;
import java.util.Deque;

/*
 * A stack whose getMin() operation is O(1).
 * s holds all the items; min always keeps the smallest item on top.
 * Equal items are also pushed onto min (<=); otherwise the minimum is lost when the second copy is popped.
 */
public class MinStack {
    Deque<Integer> s = new ArrayDeque<>();
    Deque<Integer> min = new ArrayDeque<>();

    void push(int x) {
        s.push(x);
        if (min.isEmpty() || x <= min.peek())
            min.push(x);
    }

    int pop() {
        int x = s.pop();                 // NoSuchElementException if empty
        if (x == min.peek()) min.pop();  // x is an int, so values are compared
        return x;
    }

    int getMin() { return min.peek(); }

    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(3);
        stack.push(7);
        stack.push(3);
        System.out.println("getMin(): " + stack.getMin());
        System.out.println("pop(): " + stack.pop() + ", getMin(): " + stack.getMin());
        System.out.println("pop(): " + stack.pop() + ", getMin(): " + stack.getMin());
        System.out.println("pop(): " + stack.pop() + ", getMin(): " + stack.getMin());
    }
}

/* Expected output:
getMin(): 3
pop(): 3, getMin(): 3
pop(): 7, getMin(): 3
pop(): 3, getMin(): 5
*/
