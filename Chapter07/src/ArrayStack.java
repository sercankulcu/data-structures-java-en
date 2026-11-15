/*
 * Fixed-capacity array-based stack.
 * top is the index of the last item; in an empty stack top = -1, size = top + 1.
 * push on a full stack -> overflow, pop on an empty stack -> underflow.
 * All operations are O(1).
 */
public class ArrayStack<E> implements Stack<E> {
    private E[] data;
    private int top = -1;                    // -1 -> empty stack

    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) { data = (E[]) new Object[capacity]; }

    public boolean isEmpty() { return top == -1; }
    public int size()        { return top + 1; }
    public E top()           { return isEmpty() ? null : data[top]; }

    public void push(E x) {
        if (top == data.length - 1) throw new IllegalStateException("Overflow");
        data[++top] = x;
    }

    public E pop() {
        if (isEmpty()) throw new IllegalStateException("Underflow");
        E x = data[top];
        data[top--] = null;                  // drop the reference
        return x;
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new ArrayStack<>(4);   // array of 4 cells

        stack.push(10);
        stack.push(15);
        stack.push(20);
        System.out.println("top(): " + stack.top() + ", size: " + stack.size());
        System.out.println("pop(): " + stack.pop() + ", size: " + stack.size());
        stack.push(25);
        stack.push(30);
        System.out.println("size: " + stack.size() + " (array full)");

        // Pushing onto a full stack -> overflow
        try {
            stack.push(40);
        } catch (IllegalStateException e) {
            System.out.println("push(40): " + e.getMessage());
        }

        // Empty the stack: last in, first out
        while (!stack.isEmpty())
            System.out.print(stack.pop() + " ");
        System.out.println();

        // On an empty stack top() returns null and pop() throws an exception
        System.out.println("top(): " + stack.top());
        try {
            stack.pop();
        } catch (IllegalStateException e) {
            System.out.println("pop(): " + e.getMessage());
        }
    }
}

/* Expected output:
top(): 20, size: 3
pop(): 20, size: 2
size: 4 (array full)
push(40): Overflow
30 25 15 10
top(): null
pop(): Underflow
*/
