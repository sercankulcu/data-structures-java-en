// Java interface for the Stack ADT (Slide 18).
// The interface says WHAT is done; HOW it is done is left to the class (ArrayStack).
public interface Stack<E> {
	int size();         // number of elements
	boolean isEmpty();  // is the stack empty?
	void push(E e);     // add on top
	E top();            // return the top element (without removing it)
	E pop();            // remove and return the top element
}
