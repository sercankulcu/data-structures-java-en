// AVL tree: every node has a balance factor bf = h(left) - h(right), and bf stays in {-1, 0, +1}.
// Insertion and deletion work as in a BST; as the recursion returns, rebalance is called on every node of the path.
public class AvlTree {

	static class AvlNode {
		int key;
		AvlNode left, right;
		int height;         // leaf: 0

		AvlNode(int key) {
			this.key = key;
			this.height = 0;
		}
	}

	AvlNode root;

	// The height of an empty subtree is -1
	int h(AvlNode d) {
		return d == null ? -1 : d.height;
	}

	// Balance factor: positive means left-heavy, negative means right-heavy
	int bf(AvlNode d) {
		return h(d.left) - h(d.right);
	}

	void update(AvlNode d) {
		d.height = 1 + Math.max(h(d.left), h(d.right));
	}

	// Left-heavy y: x moves up, y becomes the right child of x
	AvlNode rotateRight(AvlNode y) {
		AvlNode x = y.left;
		y.left = x.right;  // T2 -> y.left
		x.right = y;       // y -> x.right
		update(y);         // lower node first
		update(x);
		return x;          // new root
	}

	// Mirror image of rotateRight (left <-> right)
	AvlNode rotateLeft(AvlNode x) {
		AvlNode y = x.right;
		x.right = y.left;  // T2 -> x.right
		y.left = x;        // x -> y.left
		update(x);         // lower node first
		update(y);
		return y;          // new root
	}

	AvlNode rebalance(AvlNode d) {
		update(d);
		if (bf(d) > 1) {         // left-heavy
			if (bf(d.left) < 0)  // LR
				d.left = rotateLeft(d.left);
			return rotateRight(d); // LL
		}
		if (bf(d) < -1) {        // right-heavy
			if (bf(d.right) > 0) // RL
				d.right = rotateRight(d.right);
			return rotateLeft(d); // RR
		}
		return d;
	}

	AvlNode insert(AvlNode d, int k) {
		if (d == null) return new AvlNode(k);
		if (k < d.key)
			d.left = insert(d.left, k);
		else if (k > d.key)
			d.right = insert(d.right, k);
		else return d;          // no duplicates
		return rebalance(d);
	}

	// BST deletion + rebalance on return; more than one ancestor may need a rotation
	AvlNode delete(AvlNode d, int k) {
		if (d == null) return null;     // absent
		if (k < d.key)
			d.left = delete(d.left, k);
		else if (k > d.key)
			d.right = delete(d.right, k);
		else if (d.left == null)
			return d.right;             // leaf / right child only
		else if (d.right == null)
			return d.left;              // left child only
		else {                          // two children: successor
			AvlNode successor = d.right;
			while (successor.left != null)
				successor = successor.left;
			d.key = successor.key;
			d.right = delete(d.right, successor.key);
		}
		return rebalance(d);
	}

	// Prints the shape of the tree: key[bf](left, right), empty child "-"
	String structure(AvlNode d) {
		if (d == null) return "-";
		String s = d.key + "[" + bf(d) + "]";
		if (d.left == null && d.right == null) return s;
		return s + "(" + structure(d.left) + ", " + structure(d.right) + ")";
	}

	void insertAndPrint(int k) {
		root = insert(root, k);
		System.out.println("insert " + k + ": " + structure(root));
	}

	void deleteAndPrint(int k) {
		root = delete(root, k);
		System.out.println("delete " + k + ": " + structure(root));
	}

	public static void main(String[] args) {
		AvlTree tree = new AvlTree();
		tree.insertAndPrint(10);
		tree.insertAndPrint(20);
		tree.insertAndPrint(30);  // RR: rotateLeft at 10 -> 20(10, 30)
		tree.insertAndPrint(40);
		tree.insertAndPrint(50);  // RR: rotateLeft at 30
		tree.insertAndPrint(25);  // RL: rotateRight at 40, rotateLeft at 20 -> 30(20(10, 25), 40(-, 50))
		System.out.println("height: " + tree.h(tree.root));   // 2

		tree.deleteAndPrint(40);  // one child: 50 moves up
		tree.deleteAndPrint(50);  // bf = 2 at 30, bf(20) = 0 -> single rotateRight
		tree.deleteAndPrint(99);  // not in the tree: nothing changes

		// Sample problems: 3, 2, 1 (LL) and 10, 30, 20 (RL)
		AvlTree ll = new AvlTree();
		for (int k : new int[] {3, 2, 1}) ll.root = ll.insert(ll.root, k);
		System.out.println("3, 2, 1   -> " + ll.structure(ll.root));    // 2(1, 3)
		AvlTree rl = new AvlTree();
		for (int k : new int[] {10, 30, 20}) rl.root = rl.insert(rl.root, k);
		System.out.println("10, 30, 20 -> " + rl.structure(rl.root));   // 20(10, 30)
	}
}

/* Expected output:
insert 10: 10[0]
insert 20: 10[-1](-, 20[0])
insert 30: 20[0](10[0], 30[0])
insert 40: 20[-1](10[0], 30[-1](-, 40[0]))
insert 50: 20[-1](10[0], 40[0](30[0], 50[0]))
insert 25: 30[0](20[0](10[0], 25[0]), 40[-1](-, 50[0]))
height: 2
delete 40: 30[1](20[0](10[0], 25[0]), 50[0])
delete 50: 20[-1](10[0], 30[1](25[0], -))
delete 99: 20[-1](10[0], 30[1](25[0], -))
3, 2, 1   -> 2[0](1[0], 3[0])
10, 30, 20 -> 20[0](10[0], 30[0])
*/
