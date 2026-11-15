/*
 * Array-based stack that doubles its capacity when full (dynamic array).
 * Resizing takes O(n) but happens rarely: the total cost of n pushes is < 3n,
 * so push is amortized O(1).
 */
public class DynamicArrayStack<E> implements Stack<E> {
    private E[] data;
    private int top = -1;                    // -1 -> empty stack

    @SuppressWarnings("unchecked")
    public DynamicArrayStack(int capacity) { data = (E[]) new Object[capacity]; }

    public boolean isEmpty() { return top == -1; }
    public int size()        { return top + 1; }
    public E top()           { return isEmpty() ? null : data[top]; }
    public int capacity()    { return data.length; }   // current length of the array

    public void push(E x) {
        if (top == data.length - 1)
            resize(2 * data.length);         // grow instead of overflowing
        data[++top] = x;
    }

    public E pop() {
        if (isEmpty()) throw new IllegalStateException("Underflow");
        E x = data[top];
        data[top--] = null;                  // drop the reference
        return x;
    }

    @SuppressWarnings("unchecked")
    private void resize(int newCap) {
        E[] bigger = (E[]) new Object[newCap];
        for (int i = 0; i <= top; i++)
            bigger[i] = data[i];
        data = bigger;
        System.out.println("  resize(" + newCap + "): " + (top + 1) + " items copied");
    }

    public static void main(String[] args) {
        DynamicArrayStack<Integer> stack = new DynamicArrayStack<>(2);   // capacity 2

        for (int x = 10; x <= 50; x += 10) {
            System.out.println("push(" + x + ")");
            stack.push(x);
        }
        System.out.println("size: " + stack.size() + ", capacity: " + stack.capacity());

        while (!stack.isEmpty())
            System.out.print(stack.pop() + " ");
        System.out.println();
    }
}

/* Expected output:
push(10)
push(20)
push(30)
  resize(4): 2 items copied
push(40)
push(50)
  resize(8): 4 items copied
size: 5, capacity: 8
50 40 30 20 10
*/
