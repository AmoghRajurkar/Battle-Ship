public class GuessBoard extends Screen{
    private final char[][] board;
    private final int SIZE = 10;

	// GuessBoard constructor
    public GuessBoard() {
        board = new char[SIZE][SIZE];
        // Initialize board with unknown locations
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = '~';
            }
        }
    }

    // Updates the board after an attack
    public void updateBoard(int row, int col, char result) {
        board[row][col] = result;
    }
    
    // Checks whether a location has already been attacked
    public boolean hasBeenAttacked(int row, int col) {
        return board[row][col] == 'X' || board[row][col] == 'O';
    }

    // Returns the entire board
    public char[][] getBoard() {
        return board;
    }
}

