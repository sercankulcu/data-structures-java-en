// Red-black tree: insertion and the fix-up after insertion (fixUp),
// deletion and the fix-up after deletion ("double black", deleteFixUp).
// Rules: the root is black, NIL (null) is black, the children of a red node are black,
// every path has the same number of black nodes (black height).
public class RedBlackTree {

	static final boolean RED = true;
	static final boolean BLACK = false;

	static class Node {
		int key;
		Node left, right, parent;
		boolean color;

		Node(int key) {
			this.key = key;
			this.color = RED;   // a new node is colored red
		}
	}

	Node root;

	// NIL (null) counts as black
	boolean isRed(Node n) {
		return n != null && n.color == RED;
	}

	// is x - p - g a zigzag (triangle)?
	boolean isTriangle(Node x, Node p, Node g) {
		return (p == g.left) != (x == p.left);
	}

	// rotate(a, b): b is a child of a; moves b up into a's place
	// (right rotation if b is on the left, left rotation if on the right; parent links too)
	void rotate(Node a, Node b) {
		Node up = a.parent;
		if (b == a.left) {              // right rotation
			a.left = b.right;
			if (b.right != null) b.right.parent = a;
			b.right = a;
		} else {                        // left rotation
			a.right = b.left;
			if (b.left != null) b.left.parent = a;
			b.left = a;
		}
		a.parent = b;
		b.parent = up;
		if (up == null) root = b;       // if a was the root, b is the new root
		else if (up.left == a) up.left = b;
		else up.right = b;
	}

	// Adds a leaf as in a BST and links its parent; returns null if the key is present
	Node bstInsert(int key) {
		Node parent = null, d = root;
		while (d != null) {
			parent = d;
			if (key < d.key) d = d.left;
			else if (key > d.key) d = d.right;
			else return null;           // no duplicates
		}
		Node newNode = new Node(key);
		newNode.parent = parent;
		if (parent == null) root = newNode;
		else if (key < parent.key) parent.left = newNode;
		else parent.right = newNode;
		return newNode;
	}

	void insert(int key) {
		Node x = bstInsert(key);
		if (x == null) return;
		x.color = RED;
		fixUp(x);
	}

	void fixUp(Node x) {            // x: new, red
		while (x != root && isRed(x.parent)) {
			Node p = x.parent, g = p.parent;        // p is red, not the root: g exists
			Node u = (p == g.left) ? g.right : g.left; // uncle
			if (isRed(u)) {             // red uncle
				p.color = u.color = BLACK;
				g.color = RED;
				x = g;                  // problem moves to g
			} else {                    // black uncle
				if (isTriangle(x, p, g)) { // zigzag
					rotate(p, x);       // make it a line
					Node t = x; x = p; p = t;
				}
				rotate(g, p);           // line
				p.color = BLACK; g.color = RED;
			}
		}
		root.color = BLACK;
	}

	// Deletion: first a BST deletion, then a "double black" fix-up if needed.
	// Returns false if the key is absent.
	boolean delete(int key) {
		Node z = root;
		while (z != null && z.key != key)
			z = (key < z.key) ? z.left : z.right;
		if (z == null) return false;
		if (z.left != null && z.right != null) { // two children: move the successor's key up
			Node successor = z.right;
			while (successor.left != null) successor = successor.left;
			z.key = successor.key;
			z = successor;                      // now a node with at most one child is removed
		}
		Node c = (z.left != null) ? z.left : z.right; // takes z's place (may be null)
		Node p = z.parent;
		transplant(z, c);
		if (z.color == BLACK) {                 // removing a red node breaks no rule
			if (isRed(c)) c.color = BLACK;      // a red child is colored black: done
			else deleteFixUp(c, p);             // c became "double black"
		}
		return true;
	}

	// Removes z from the tree and links c (may be null) in its place
	void transplant(Node z, Node c) {
		if (c != null) c.parent = z.parent;
		if (z.parent == null) root = c;
		else if (z == z.parent.left) z.parent.left = c;
		else z.parent.right = c;
	}

	// x: the double-black node (may be null), p: the parent of x.
	// s: the sibling of x; because of the double black, s is never null.
	void deleteFixUp(Node x, Node p) {
		while (x != root && !isRed(x)) {
			if (x == p.left) {
				Node s = p.right;
				if (isRed(s)) {                     // case 1: red sibling
					s.color = BLACK; p.color = RED;
					rotate(p, s);                   // left rotation
					s = p.right;                    // the new sibling is black
				}
				if (!isRed(s.left) && !isRed(s.right)) { // case 2: black nephews
					s.color = RED;
					x = p;                          // the double black moves up to the parent
					p = x.parent;
				} else {
					if (!isRed(s.right)) {          // case 3: only the near nephew is red
						s.left.color = BLACK; s.color = RED;
						rotate(s, s.left);          // right rotation
						s = p.right;
					}
					s.color = p.color;              // case 4: the far nephew is red
					p.color = BLACK;
					s.right.color = BLACK;
					rotate(p, s);                   // left rotation
					x = root;                       // fix-up done
				}
			} else {                                // mirror: x is a right child
				Node s = p.left;
				if (isRed(s)) {                     // case 1
					s.color = BLACK; p.color = RED;
					rotate(p, s);                   // right rotation
					s = p.left;
				}
				if (!isRed(s.left) && !isRed(s.right)) { // case 2
					s.color = RED;
					x = p;
					p = x.parent;
				} else {
					if (!isRed(s.left)) {           // case 3
						s.right.color = BLACK; s.color = RED;
						rotate(s, s.right);         // left rotation
						s = p.left;
					}
					s.color = p.color;              // case 4
					p.color = BLACK;
					s.left.color = BLACK;
					rotate(p, s);                   // right rotation
					x = root;
				}
			}
		}
		if (x != null) x.color = BLACK;             // red + black: color it black
	}

	// Black height (NIL excluded); -1 if a rule is broken
	int blackHeight(Node d) {
		if (d == null) return 0;
		if (isRed(d) && (isRed(d.left) || isRed(d.right))) return -1; // two reds in a row
		int left = blackHeight(d.left), right = blackHeight(d.right);
		if (left < 0 || left != right) return -1;                      // not equal
		return left + (isRed(d) ? 0 : 1);
	}

	// Prints the shape: key + color (R / B), empty child "-"
	String structure(Node d) {
		if (d == null) return "-";
		String s = d.key + (isRed(d) ? "R" : "B");
		if (d.left == null && d.right == null) return s;
		return s + "(" + structure(d.left) + ", " + structure(d.right) + ")";
	}

	public static void main(String[] args) {
		RedBlackTree tree = new RedBlackTree();
		// 30: uncle NIL, line -> rotate at 10; 15: red uncle -> recolor;
		// 12: uncle NIL, triangle -> two rotations; 5: red uncle -> recolor
		for (int k : new int[] {10, 20, 30, 15, 12, 5}) {
			tree.insert(k);
			System.out.println("insert " + k + ": " + tree.structure(tree.root)
				+ "  black height: " + tree.blackHeight(tree.root));
		}
		// Final: 20B(12R(10B(5R, -), 15B), 30B)

		// Deletion: 5 is a red leaf (no fix-up); 30 is a black leaf (double black,
		// sibling 12 is red -> case 1, then case 2); 20 has one child
		// (red child 15 is colored black); 12 is a root with two children (successor 15's
		// key moves up, the double black ends at the root); 99 is not in the tree
		for (int k : new int[] {5, 30, 20, 12, 99}) {
			boolean deleted = tree.delete(k);
			System.out.println("delete " + k + (deleted ? "" : " (not found)") + ": " + tree.structure(tree.root)
				+ "  black height: " + tree.blackHeight(tree.root));
		}
	}
}

/* Expected output:
insert 10: 10B  black height: 1
insert 20: 10B(-, 20R)  black height: 1
insert 30: 20B(10R, 30R)  black height: 1
insert 15: 20B(10B(-, 15R), 30B)  black height: 2
insert 12: 20B(12B(10R, 15R), 30B)  black height: 2
insert 5: 20B(12R(10B(5R, -), 15B), 30B)  black height: 2
delete 5: 20B(12R(10B, 15B), 30B)  black height: 2
delete 30: 12B(10B, 20B(15R, -))  black height: 2
delete 20: 12B(10B, 15B)  black height: 2
delete 12: 15B(10R, -)  black height: 1
delete 99 (not found): 15B(10R, -)  black height: 1
*/
