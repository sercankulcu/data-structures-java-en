/*
 * Stack abstract data type: items are added and removed only at the top (LIFO).
 * ArrayStack and DynamicArrayStack implement this interface.
 *
 * Note: it has the same name as java.util.Stack; the files in this folder do not
 * use java.util.Stack, and when a library stack is needed they use Deque / ArrayDeque.
 */
public interface Stack<E> {
    int size();          // number of items
    boolean isEmpty();   // is the stack empty?
    void push(E e);      // adds a new item on top
    E top();             // returns the top item without removing it; null if empty
    E pop();             // removes and returns the top item; exception if empty
}
