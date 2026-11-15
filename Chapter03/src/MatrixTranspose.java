// Matrix transpose: the transpose of an m x n matrix is n x m. O(m*n)
public class MatrixTranspose {

	public static void main(String[] args) {
		int[][] m = {
				{1, 2, 3},
				{4, 5, 6}
		};
		System.out.println("m (2 x 3):");
		printMatrix(m);

		int[][] t = transpose(m);
		System.out.println("t (3 x 2):");
		printMatrix(t);
	}

	// Rows become columns and columns become rows: t[j][i] = m[i][j]
	static int[][] transpose(int[][] m) {
		int rows = m.length;
		int cols = m[0].length;
		int[][] t = new int[cols][rows];
		for (int i = 0; i < rows; i++)
			for (int j = 0; j < cols; j++)
				t[j][i] = m[i][j];
		return t;
	}

	// Each row is printed up to its own length
	static void printMatrix(int[][] m) {
		for (int[] row : m) {
			for (int x : row)
				System.out.print(x + " ");
			System.out.println();
		}
	}
}

/* Expected output:
m (2 x 3):
1 2 3
4 5 6
t (3 x 2):
1 4
2 5
3 6
*/
