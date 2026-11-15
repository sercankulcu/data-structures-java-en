// Splay tree: the accessed node is moved to the root with zig, zig-zig and zig-zag steps.
// Nodes keep no balance information; operations take amortized O(log n).
public class SplayTree {

	static class Node {
		int key;
		Node left, right, parent;

		Node(int key) {
			this.key = key;
		}
	}

	Node root;

	// rotate(a, b): b is a child of a; moves b up into a's place (same as in the red-black code)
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
		if (up == null) root = b;
		else if (up.left == a) up.left = b;
		else up.right = b;
	}

	// Are x and p children on the same side? (left-left or right-right)
	boolean sameSide(Node x, Node p, Node g) {
		return (x == p.left) == (p == g.left);
	}

	void splay(Node x) {
		while (x != root) {
			Node p = x.parent, g = p.parent;
			if (g == null)                // zig
				rotate(p, x);
			else if (sameSide(x, p, g)) { // zig-zig
				rotate(g, p);   // grandparent first
				rotate(p, x);
			} else {                      // zig-zag
				rotate(p, x);   // parent first
				rotate(g, x);
			}
		}
	}

	// Ordinary BST search; the node found (or the last one visited) is moved to the root
	boolean search(int key) {
		Node d = root, last = null;
		while (d != null) {
			last = d;
			if (key < d.key) d = d.left;
			else if (key > d.key) d = d.right;
			else break;
		}
		if (last != null) splay(last);
		return d != null;
	}

	// Inserts as in a BST without splaying (only to build the sample tree)
	Node bstInsert(int key) {
		Node parent = null, d = root;
		while (d != null) {
			parent = d;
			if (key < d.key) d = d.left;
			else if (key > d.key) d = d.right;
			else return d;              // already present
		}
		Node newNode = new Node(key);
		newNode.parent = parent;
		if (parent == null) root = newNode;
		else if (key < parent.key) parent.left = newNode;
		else parent.right = newNode;
		return newNode;
	}

	// Insertion in a splay tree: insert as in a BST, then move the new node to the root
	void insert(int key) {
		splay(bstInsert(key));
	}

	// Prints the shape: key(left, right), empty child "-"
	String structure(Node d) {
		if (d == null) return "-";
		if (d.left == null && d.right == null) return String.valueOf(d.key);
		return d.key + "(" + structure(d.left) + ", " + structure(d.right) + ")";
	}

	public static void main(String[] args) {
		SplayTree tree = new SplayTree();
		for (int k : new int[] {80, 40, 90, 20, 60, 10, 30, 50, 70})
			tree.bstInsert(k);
		System.out.println("initial:    " + tree.structure(tree.root));
		// 80(40(20(10, 30), 60(50, 70)), 90)

		tree.search(50);   // zig-zag (60, 40), then zig (80)
		System.out.println("search(50): " + tree.structure(tree.root));
		// 50(40(20(10, 30), -), 80(60(-, 70), 90))

		tree.search(10);   // zig-zig (40, 20), then zig (50)
		System.out.println("search(10): " + tree.structure(tree.root));
		// 10(-, 50(20(-, 40(30, -)), 80(60(-, 70), 90)))

		tree.insert(55);   // the inserted node is also moved to the root
		System.out.println("insert(55): " + tree.structure(tree.root));
	}
}

/* Expected output:
initial:    80(40(20(10, 30), 60(50, 70)), 90)
search(50): 50(40(20(10, 30), -), 80(60(-, 70), 90))
search(10): 10(-, 50(20(-, 40(30, -)), 80(60(-, 70), 90)))
insert(55): 55(50(10(-, 20(-, 40(30, -))), -), 60(-, 80(70, 90)))
*/
