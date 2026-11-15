// Queries on a BST with int keys: successor, predecessor, range query and BST validation (isBST).
public class BstQueries {

	static class TreeNode {
		int data;
		TreeNode left, right;

		TreeNode(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}

	static TreeNode insert(TreeNode root, int data) {
		if (root == null) return new TreeNode(data);
		if (data < root.data)
			root.left = insert(root.left, data);
		else if (data > root.data)
			root.right = insert(root.right, data);
		return root;  // duplicate keys are not inserted
	}

	// Successor: the smallest key greater than x (null if none). O(h)
	static TreeNode successor(TreeNode root, int x) {
		TreeNode candidate = null; // smallest key greater than x
		while (root != null) {
			if (x < root.data) {
				candidate = root;  // root is a candidate
				root = root.left;  // anything smaller is on the left
			} else
				root = root.right; // keys greater than x are on the right
		}
		return candidate;
	}

	// Predecessor: the largest key smaller than x (null if none). Mirror image of successor
	static TreeNode predecessor(TreeNode root, int x) {
		TreeNode candidate = null; // largest key smaller than x
		while (root != null) {
			if (x > root.data) {
				candidate = root;  // root is a candidate
				root = root.right; // anything larger is on the right
			} else
				root = root.left;  // keys smaller than x are on the left
		}
		return candidate;
	}

	// Prints the keys in [lo, hi] in order. O(h + s), s: number of keys printed
	static void range(TreeNode k, int lo, int hi) {
		if (k == null) return;
		if (lo < k.data)           // candidates on the left
			range(k.left, lo, hi);
		if (lo <= k.data && k.data <= hi)
			System.out.print(k.data + " ");
		if (k.data < hi)           // candidates on the right
			range(k.right, lo, hi);
	}

	// Every node must fall in the open interval (min, max) inherited from its ancestors. O(n)
	// first call: isBST(root, Long.MIN_VALUE, Long.MAX_VALUE)
	static boolean isBST(TreeNode k, long min, long max) {
		if (k == null) return true;
		if (k.data <= min || k.data >= max)
			return false;          // out of range
		return isBST(k.left, min, k.data)
			&& isBST(k.right, k.data, max);
	}

	static String show(TreeNode d) {
		return d == null ? "none" : String.valueOf(d.data);
	}

	public static void main(String[] args) {
		// Tree: 6(4(2, 5), 8(7, 9))
		TreeNode root = null;
		for (int a : new int[] {6, 4, 8, 2, 5, 7, 9})
			root = insert(root, a);
		System.out.println("successor(5) = " + show(successor(root, 5)));      // 6
		System.out.println("successor(6) = " + show(successor(root, 6)));      // 7
		System.out.println("successor(9) = " + show(successor(root, 9)));      // none
		System.out.println("predecessor(6) = " + show(predecessor(root, 6)));  // 5
		System.out.println("predecessor(2) = " + show(predecessor(root, 2)));  // none

		// Tree: 8(4(2, 6(5, 7)), 12(10, 14))
		TreeNode root2 = null;
		for (int a : new int[] {8, 4, 12, 2, 6, 10, 14, 5, 7})
			root2 = insert(root2, a);
		System.out.print("range(root, 5, 10): ");
		range(root2, 5, 10);                                     // 5 6 7 8 10
		System.out.println();

		// Tree: 6(2(1, 4(3)), 8) is a valid BST
		TreeNode root3 = null;
		for (int a : new int[] {6, 2, 8, 1, 4, 3})
			root3 = insert(root3, a);
		System.out.println("isBST = " + isBST(root3, Long.MIN_VALUE, Long.MAX_VALUE)); // true
		// Attach 7 by hand as the right child of 4: 4 < 7 holds, but 7 cannot be left of 6
		root3.left.right.right = new TreeNode(7);
		System.out.println("after adding 7, isBST = "
			+ isBST(root3, Long.MIN_VALUE, Long.MAX_VALUE));  // false
	}
}

/* Expected output:
successor(5) = 6
successor(6) = 7
successor(9) = none
predecessor(6) = 5
predecessor(2) = none
range(root, 5, 10): 5 6 7 8 10
isBST = true
after adding 7, isBST = false
*/
