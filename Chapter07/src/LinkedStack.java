/*
 * Linked-list-based stack: the top of the stack is the head of the list.
 * push and pop work at the head of the list, with no shifting -> O(1).
 * There is no capacity limit; each item carries one extra reference (next).
 */
public class LinkedStack {

    // Each item of the stack is kept in a node
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }   // next = null
    }

    Node top;          // top of the stack
    int size;

    public boolean isEmpty() { return top == null; }
    public int size()        { return size; }

    public void push(int data) {
        Node temp = new Node(data);
        temp.next = top;         // link first so the old list is not lost
        top = temp;
        size++;
    }

    public int pop() {
        if (top == null)
            throw new IllegalStateException("Underflow: stack is empty");
        int result = top.data;
        top = top.next;          // the old top node is left to the garbage collector
        size--;
        return result;
    }

    // Returns the top item without removing it
    public int top() {
        if (top == null)
            throw new IllegalStateException("Underflow: stack is empty");
        return top.data;
    }

    public static void main(String[] args) {
        LinkedStack stack = new LinkedStack();
        stack.push(10);
        stack.push(15);          // stack (top to bottom): 15 -> 10
        System.out.println("top(): " + stack.top() + ", size: " + stack.size());

        // Three pops with two items: the third one underflows
        try {
            for (int k = 0; k < 3; k++)
                System.out.println(stack.pop());
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}

/* Expected output:
top(): 15, size: 2
15
10
Underflow: stack is empty
*/
