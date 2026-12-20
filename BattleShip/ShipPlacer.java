import java.util.Scanner;

public class ShipPlacer {
    private final Scanner input;
    private final Screen screen = new Screen();
    private final String[] shipNames = {"Aircraft Carrier", "Battleship", "Cruiser", "Submarine", "Destroyer"};
    private final char[] shipSymbols = {'C', 'B', 'R', 'S', 'D'};
    private final int[] shipLengths = {5, 4, 3, 3, 2};

    public ShipPlacer() {
        input = new Scanner(System.in);
    }

    // Places all five ships on a player's board
    public void placeAllShips(ShipBoard board) {
        for (int i = 0; i < shipNames.length; i++) {
            System.out.println("Place your " + shipNames[i]);
            screen.displayBoard(board.getBoard());
            boolean placed = false;

            while (!placed) {
                System.out.print("Enter starting row (A-J): ");
                String rowInput = input.nextLine().toUpperCase();

                System.out.print("Enter starting column (0-9): ");
                int colInput = input.nextInt();
                input.nextLine();

                System.out.print("Vertical or horizontal? (V/H): ");
                String direction = input.nextLine().toUpperCase();

                int row = 0;
                if(rowInput.charAt(0) == 'A') {row = 0;}
				if(rowInput.charAt(0) == 'B') {row = 1;}
				if(rowInput.charAt(0) == 'C') {row = 2;}
				if(rowInput.charAt(0) == 'D') {row = 3;}
				if(rowInput.charAt(0) == 'E') {row = 4;}
				if(rowInput.charAt(0) == 'F') {row = 5;}
				if(rowInput.charAt(0) == 'G') {row = 6;}
				if(rowInput.charAt(0) == 'H') {row = 7;}
				if(rowInput.charAt(0) == 'I') {row = 8;}
				if(rowInput.charAt(0) == 'J') {row = 9;}
                int col = colInput;

                boolean vertical = direction.equals("V");

                if (canPlaceShip(board, row, col, shipLengths[i], vertical)) {
                    placeShip(board, row, col, shipSymbols[i], shipLengths[i], vertical);
                    placed = true;
                } else {
                    System.out.println("Invalid placement. Try again.");
                }
            }
        }
        screen.clearScreenCommand();
        System.out.println("All ships have been placed!");
        System.out.println();
        screen.displayBoard(board.getBoard());
        screen.pause();
    }

    // Checks whether a ship can be placed at a location
    public boolean canPlaceShip(ShipBoard board, int row, int col, int length, boolean vertical) {
        // Check starting coordinates
        if (row < 0 || row >= 10 || col < 0 || col >= 10) {
            return false;
        }

        // Check whether the ship fits on the board
        if (vertical && row + length > 10) {
            return false;
        }
        if (!vertical && col + length > 10) {
            return false;
        }

        // Check whether any locations are already occupied
        for (int i = 0; i < length; i++) {
            int currentRow;
            int currentCol;

			if(vertical){
				currentRow = row + i;
				currentCol = col;
			} else {
				currentRow = row;
				currentCol = col + i;
			}

            if (board.getLocation(currentRow, currentCol) != '~') {
                return false;
            }
        }
        return true;
    }

	// After every check is done, this method changes the actual boards
    public void placeShip(ShipBoard board, int row, int col, char symbol, int length, boolean vertical) {
        for (int i = 0; i < length; i++) {
			int currentRow = 0;
            int currentCol = 0;
			if(vertical){
				currentRow = row + i;
				currentCol = col;
			} else {
				currentRow = row;
				currentCol = col + i;
			}
			board.placeShip(currentRow, currentCol, symbol);
        }
    }
}



