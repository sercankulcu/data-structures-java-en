// A linked structure from a matrix: each node points to the node to its right and the node below.
public class MatrixToLinkedList {

	// Node class - two links: right and down
	static class Node {
		int data;
		Node right, down;

		Node(int data) {
			this.data = data;
		}
	}

	// Creates one node per cell, starting from the bottom right: O(rows * cols).
	// Thanks to the table d, the right and down paths share the same node; a recursive
	// version that calls build(i, j+1) and build(i+1, j) directly creates the same
	// cell many times (an exponential number of nodes).
	static Node build(int[][] m) {
		int r = m.length, c = m[0].length;
		Node[][] d = new Node[r][c];
		for (int i = r - 1; i >= 0; i--)
			for (int j = c - 1; j >= 0; j--) {
				Node n = new Node(m[i][j]);
				if (j + 1 < c) n.right = d[i][j + 1];
				if (i + 1 < r) n.down = d[i + 1][j];
				d[i][j] = n;
			}
		return d[0][0];
	}

	// Display row by row - each node once: O(rows * cols)
	static void display(Node start) {
		Node down = start;
		while (down != null) {       // rows
			Node right = down;
			while (right != null) {  // columns
				System.out.print(right.data + " ");
				right = right.right;
			}
			System.out.println();
			down = down.down;
		}
	}

	public static void main(String[] args) {
		int[][] matrix = { { 1, 2, 3 },
		                   { 4, 5, 6 },
		                   { 7, 8, 9 } };
		Node start = build(matrix);
		display(start);   // 1 2 3 / 4 5 6 / 7 8 9

		// Sharing check: the node below (0,1) and the node right of (1,0) are the same (5)
		System.out.println("Same node? " + (start.right.down == start.down.right)); // true
	}
}

/* Expected output:
1 2 3
4 5 6
7 8 9
Same node? true
*/
