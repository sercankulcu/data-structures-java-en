// The positional list ADT: Goodrich-Tamassia.
// A position stays attached to its element; thanks to the header/trailer sentinel
// nodes every insertion happens between two real nodes. All operations are O(1).
public class PositionalList<E> {

	// A position only gives its element; in a linked implementation position = node
	public interface Position<E> {
		E getElement();
	}

	private static class Node<E> implements Position<E> {
		E data;
		Node<E> prev, next;

		Node(Node<E> p, E e, Node<E> n) {
			prev = p;
			data = e;
			next = n;
		}

		@Override
		public E getElement() {
			if (next == null)   // a removed node has its links set to null
				throw new IllegalStateException("Position no longer valid");
			return data;
		}
	}

	private final Node<E> header = new Node<>(null, null, null);   // head sentinel
	private final Node<E> trailer = new Node<>(header, null, null); // tail sentinel
	private int size = 0;

	public PositionalList() {
		header.next = trailer;
	}

	// Is the position a valid node of this list? If so, cast it to Node
	private Node<E> validate(Position<E> p) {
		if (!(p instanceof Node<E> n))
			throw new IllegalArgumentException("Invalid position");
		if (n.next == null)
			throw new IllegalArgumentException("Position is no longer in the list");
		return n;
	}

	// Sentinel nodes are never handed out as positions
	private Position<E> position(Node<E> n) {
		return (n == header || n == trailer) ? null : n;
	}

	public int size() { return size; }
	public boolean isEmpty() { return size == 0; }
	public Position<E> first() { return position(header.next); }
	public Position<E> last() { return position(trailer.prev); }
	public Position<E> before(Position<E> p) { return position(validate(p).prev); }
	public Position<E> after(Position<E> p) { return position(validate(p).next); }

	// The new node points to its two neighbors, then the neighbors to the new node: 4 assignments
	private Position<E> addBetween(E e, Node<E> pred, Node<E> succ) {
		Node<E> newest = new Node<>(pred, e, succ);
		pred.next = newest;
		succ.prev = newest;
		size++;
		return newest;
	}

	public Position<E> addFirst(E e) { return addBetween(e, header, header.next); }
	public Position<E> addLast(E e) { return addBetween(e, trailer.prev, trailer); }

	public Position<E> addBefore(Position<E> p, E e) {
		Node<E> n = validate(p);
		return addBetween(e, n.prev, n);
	}

	public Position<E> addAfter(Position<E> p, E e) {
		Node<E> n = validate(p);
		return addBetween(e, n, n.next);
	}

	public E set(Position<E> p, E e) {
		Node<E> n = validate(p);
		E old = n.data;
		n.data = e;
		return old;
	}

	public E remove(Position<E> p) {
		Node<E> n = validate(p);
		n.prev.next = n.next;   // the neighbors are linked to each other
		n.next.prev = n.prev;
		size--;
		E data = n.data;
		n.data = null;          // the node is made invalid
		n.prev = n.next = null;
		return data;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		for (Node<E> n = header.next; n != trailer; n = n.next) {
			sb.append(n.data);
			if (n.next != trailer)
				sb.append(", ");
		}
		return sb.append("]").toString();
	}

	public static void main(String[] args) {
		PositionalList<String> list = new PositionalList<>();
		Position<String> p = list.addFirst("A");
		Position<String> c = list.addLast("C");
		System.out.println(list);                           // [A, C]

		Position<String> b = list.addAfter(p, "B");         // O(1): no walking
		System.out.println("addAfter(p, B): " + list);      // [A, B, C]
		System.out.println("after(p) = " + list.after(p).getElement());    // B
		System.out.println("before(c) = " + list.before(c).getElement());  // B

		list.addBefore(p, "X");                             // at the very front
		System.out.println("addBefore(p, X): " + list);     // [X, A, B, C]
		// The indices shifted, but the positions stayed attached to their elements
		System.out.println("p is still " + p.getElement()); // A

		list.set(b, "b");
		System.out.println("set(b, b): " + list);           // [X, A, b, C]
		System.out.println("remove(p) = " + list.remove(p));    // A
		System.out.println(list + ", size = " + list.size());   // [X, b, C], 3
		System.out.println("first = " + list.first().getElement()
				+ ", last = " + list.last().getElement());      // X, C
		try {
			list.remove(p);                                 // a removed position
		} catch (IllegalArgumentException e) {
			System.out.println("Removed position -> IllegalArgumentException");
		}
	}
}

/* Expected output:
[A, C]
addAfter(p, B): [A, B, C]
after(p) = B
before(c) = B
addBefore(p, X): [X, A, B, C]
p is still A
set(b, b): [X, A, b, C]
remove(p) = A
[X, b, C], size = 3
first = X, last = C
Removed position -> IllegalArgumentException
*/
