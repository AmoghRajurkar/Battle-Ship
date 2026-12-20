public class ShipBoard extends Screen{
	private char[][] board;
	private int totalShipTiles = 17;
	private int hitsRecivied;

	// ShipBoard Construtor
	public ShipBoard(){
		board = new char[10][10];
        // Initialize board with unknown locations
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                board[row][col] = '~';
            }
        }
	}

    // Places a ship at a specific location
    public void placeShip(int row, int col, char shipLetter) {
        board[row][col] = shipLetter;
    }

	public char[][] getBoard(){
		return board;
	}

	public char getLocation(int row, int col){
		return board[row][col];
	}
	
	// Processes an incoming attack
    public char receiveAttack(int row, int col) {
        if (board[row][col] == '~') {
            board[row][col] = 'O';
            return 'O';
        } else {
            board[row][col] = 'X';
            return 'X';
        }
    }
}
