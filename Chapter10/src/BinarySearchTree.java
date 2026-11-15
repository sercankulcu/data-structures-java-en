// Binary search tree (BST): search, insertion, deletion, minimum / maximum and inorder traversal.
// Every operation follows a single path from the root: O(h).
public class BinarySearchTree<E extends Comparable<E>> {

	// Generic tree node: keys are compared with compareTo
	static class BinaryTreeNode<E extends Comparable<E>> {
		E data;                       // element
		BinaryTreeNode<E> leftChild;  // left child
		BinaryTreeNode<E> rightChild; // right child

		BinaryTreeNode(E data) {
			this.data = data;
			// children start out null
		}
	}

	BinaryTreeNode<E> root;

	// true if the key is in the tree, false otherwise
	boolean search(BinaryTreeNode<E> root, E data) {
		if (root == null)
			return false;            // absent
		int k = data.compareTo(root.data); // not ==: == only compares references
		if (k == 0)
			return true;             // found
		else if (k < 0)
			return search(root.leftChild, data);
		else
			return search(root.rightChild, data);
	}

	// Descend as in a search; the new leaf goes into the null position reached
	// usage: root = insert(root, 5);
	BinaryTreeNode<E> insert(BinaryTreeNode<E> root, E data) {
		if (root == null)
			return new BinaryTreeNode<>(data);
		int k = data.compareTo(root.data);
		if (k < 0)
			root.leftChild = insert(root.leftChild, data);
		else if (k > 0)
			root.rightChild = insert(root.rightChild, data);
		// k == 0: key already present, not inserted
		return root;
	}

	// Three cases: leaf, one child, two children (replaced by the inorder successor)
	// usage: root = delete(root, 40);  (if the root is deleted, the new root arrives through this assignment)
	BinaryTreeNode<E> delete(BinaryTreeNode<E> root, E data) {
		if (root == null) return null;   // absent
		int k = data.compareTo(root.data);
		if (k < 0)
			root.leftChild = delete(root.leftChild, data);
		else if (k > 0)
			root.rightChild = delete(root.rightChild, data);
		else if (root.leftChild == null)
			return root.rightChild;  // leaf / right child only
		else if (root.rightChild == null)
			return root.leftChild;   // left child only
		else {                       // two children
			root.data = minValue(root.rightChild).data;     // copy the successor's value
			root.rightChild = delete(root.rightChild, root.data); // delete the old successor
		}
		return root;
	}

	// Precondition: node != null
	BinaryTreeNode<E> minValue(BinaryTreeNode<E> node) {
		while (node.leftChild != null)
			node = node.leftChild; // go left
		return node;  // minimum
	}

	BinaryTreeNode<E> maxValue(BinaryTreeNode<E> node) {
		while (node.rightChild != null)
			node = node.rightChild; // go right
		return node;  // maximum
	}

	// Inorder traversal: left -> root -> right, gives the keys in sorted order
	void inorder(BinaryTreeNode<E> d) {
		if (d == null) return;
		inorder(d.leftChild);   // left
		System.out.print(d.data + " ");
		inorder(d.rightChild);  // right
	}

	static BinarySearchTree<Integer> build(int... keys) {
		BinarySearchTree<Integer> tree = new BinarySearchTree<>();
		for (int a : keys)
			tree.root = tree.insert(tree.root, a);
		return tree;
	}

	static void print(String title, BinarySearchTree<Integer> tree) {
		System.out.print(title);
		tree.inorder(tree.root);
		System.out.println();
	}

	public static void main(String[] args) {
		// Tree: 6(2(1, 4(3)), 8)
		BinarySearchTree<Integer> tree = build(6, 2, 1, 4, 3, 8);
		print("inorder: ", tree);                                    // 1 2 3 4 6 8
		System.out.println("min: " + tree.minValue(tree.root).data);  // 1
		System.out.println("max: " + tree.maxValue(tree.root).data);  // 8
		tree.root = tree.insert(tree.root, 5);                        // 5 becomes the right child of 4
		print("after insert 5: ", tree);                             // 1 2 3 4 5 6 8

		// Tree: 6(4(2, 5), 8(7, 9))
		BinarySearchTree<Integer> tree2 = build(6, 4, 8, 2, 5, 7, 9);
		System.out.println("search(root, 5) = " + tree2.search(tree2.root, 5));   // true
		System.out.println("search(root, 10) = " + tree2.search(tree2.root, 10)); // false

		// Deletion: every deletion starts from the same tree: 50(40(30, 45(42)), 60(-, 70))
		int[] toDelete = {70, 45, 60, 40};
		for (int s : toDelete) {
			BinarySearchTree<Integer> a = build(50, 40, 60, 30, 45, 70, 42);
			a.root = a.delete(a.root, s);
			print("delete " + s + " -> ", a);
		}
		BinarySearchTree<Integer> a = build(50, 40, 60, 30, 45, 70, 42);
		a.root = a.delete(a.root, 40);
		System.out.println("successor that replaced 40: " + a.root.leftChild.data); // 42
		a.root = a.delete(a.root, 50);  // deleting the root: the returned value must be assigned to root
		System.out.println("root 50 deleted, new root: " + a.root.data);          // 60
	}
}

/* Expected output:
inorder: 1 2 3 4 6 8
min: 1
max: 8
after insert 5: 1 2 3 4 5 6 8
search(root, 5) = true
search(root, 10) = false
delete 70 -> 30 40 42 45 50 60
delete 45 -> 30 40 42 50 60 70
delete 60 -> 30 40 42 45 50 70
delete 40 -> 30 42 45 50 60 70
successor that replaced 40: 42
root 50 deleted, new root: 60
*/
