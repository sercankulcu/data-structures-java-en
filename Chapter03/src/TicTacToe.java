import java.util.Scanner;

// Tic-tac-toe: a 3x3 char[][] board. Every move is a single array assignment.
public class TicTacToe {
	static Scanner scanner = new Scanner(System.in); // single Scanner
	static final int NO_INPUT = Integer.MIN_VALUE;    // marks the end of input

	public static void main(String[] args) {
		char[][] board = new char[3][3];   // 3x3 game board
		char player = 'X';                 // X moves first
		boolean gameOn = true;
		initBoard(board);                  // every cell ' '
		while (gameOn) {
			showBoard(board);
			if (!makeMove(board, player)) {    // input ended
				System.out.println("\nNo input left, the game was abandoned.");
				break;
			}
			gameOn = isGameOn(board, player);
			player = (player == 'X') ? 'O' : 'X';   // switch turns
		}
		showBoard(board);
		scanner.close();
	}

	// The cells of new char[3][3] start as the 0 character; an empty cell is shown as ' '
	static void initBoard(char[][] t) {
		for (int i = 0; i < 3; i++)
			for (int j = 0; j < 3; j++)
				t[i][j] = ' ';
	}

	static void showBoard(char[][] t) {
		System.out.println("-------------");
		for (int i = 0; i < 3; i++) {
			System.out.print("| ");
			for (int j = 0; j < 3; j++)
				System.out.print(t[i][j] + " | ");
			System.out.println("\n-------------");
		}
	}

	// The user enters 1-3, the array uses 0-2; invalid/occupied cell -> ask again.
	// Returns false when the input ends.
	static boolean makeMove(char[][] t, char player) {
		int row, col;
		do {
			System.out.print("Player " + player + ": row and column (1-3): ");
			int r = readInt(), c = readInt();
			if (r == NO_INPUT || c == NO_INPUT)
				return false;
			row = r - 1;                       // the user uses 1-3, the array 0-2
			col = c - 1;
		} while (row < 0 || row > 2
				|| col < 0 || col > 2
				|| t[row][col] != ' ');
		t[row][col] = player;
		return true;
	}

	// Reads the next integer; skips input that is not a number, returns NO_INPUT when the input ends
	static int readInt() {
		while (scanner.hasNext()) {
			if (scanner.hasNextInt())
				return scanner.nextInt();
			scanner.next();                    // not a number, skip it
		}
		return NO_INPUT;
	}

	// 3 rows + 3 columns + 2 diagonals = 8 winning conditions
	static boolean hasWon(char[][] t, char o) {
		for (int i = 0; i < 3; i++)
			if ((t[i][0] == o && t[i][1] == o && t[i][2] == o)     // row i
			 || (t[0][i] == o && t[1][i] == o && t[2][i] == o))    // column i
				return true;
		return (t[0][0] == o && t[1][1] == o && t[2][2] == o)      // main diagonal
			|| (t[0][2] == o && t[1][1] == o && t[2][0] == o);     // anti-diagonal
	}

	static boolean isGameOn(char[][] t, char o) {
		if (hasWon(t, o)) {
			System.out.println("Congratulations, player " + o + " wins!");
			return false;
		}
		for (char[] row : t)
			for (char c : row)
				if (c == ' ') return true;     // an empty cell -> continue
		System.out.println("The game is a draw.");
		return false;
	}
}

/* Expected output:
-------------
|   |   |   |
-------------
|   |   |   |
-------------
|   |   |   |
-------------
Player X: row and column (1-3):
No input left, the game was abandoned.
-------------
|   |   |   |
-------------
|   |   |   |
-------------
|   |   |   |
-------------
*/
