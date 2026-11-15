// Multidimensional arrays: a 3x3 matrix, a three-dimensional array and a jagged array (Pascal's triangle).
public class MultiArrayExample {

	public static void main(String[] args) {
		int[][] matrix = new int[3][3];
		// initial values: 1..9
		for (int i = 0; i < 3; i++)          // row
			for (int j = 0; j < 3; j++)      // column
				matrix[i][j] = i * 3 + j + 1;

		System.out.println("Matrix contents:");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++)
				System.out.print(matrix[i][j] + " ");
			System.out.println();            // new line
		}

		threeDimExample();
		pascalTriangle(4);
	}

	// 3 x 3 x 3 = 27 elements; one nested loop per dimension
	static void threeDimExample() {
		int[][][] array3D = new int[3][3][3];
		for (int x = 0; x < 3; x++)
			for (int y = 0; y < 3; y++)
				for (int z = 0; z < 3; z++)
					array3D[x][y][z] = x * 9 + y * 3 + z + 1;

		System.out.println("\nThree-dimensional array:");
		for (int x = 0; x < 3; x++) {
			System.out.println("x = " + x);
			for (int y = 0; y < 3; y++) {
				for (int z = 0; z < 3; z++)
					System.out.print(array3D[x][y][z] + " ");
				System.out.println();        // row y done
			}
		}
	}

	// Jagged array: every row is a separate int[] of a different length
	static void pascalTriangle(int n) {
		int[][] p = new int[n][];            // no rows yet (null)
		for (int i = 0; i < n; i++) {
			p[i] = new int[i + 1];           // length i + 1
			p[i][0] = p[i][i] = 1;
			for (int j = 1; j < i; j++)
				p[i][j] = p[i - 1][j - 1] + p[i - 1][j];
		}

		System.out.println("\nPascal's triangle (jagged array):");
		for (int[] row : p) {
			for (int x : row)
				System.out.print(x + " ");
			System.out.println("(length = " + row.length + ")");
		}
	}
}

/* Expected output:
Matrix contents:
1 2 3
4 5 6
7 8 9

Three-dimensional array:
x = 0
1 2 3
4 5 6
7 8 9
x = 1
10 11 12
13 14 15
16 17 18
x = 2
19 20 21
22 23 24
25 26 27

Pascal's triangle (jagged array):
1 (length = 1)
1 1 (length = 2)
1 2 1 (length = 3)
1 3 3 1 (length = 4)
*/
