import java.util.Scanner;

public class BattleShip {
    private final Player player1;
    private final Player player2;
    private Player currentPlayer;
    private Player opponent;
    private boolean gameOver;
    private final ShipPlacer shipPlacer;
    private final Scanner input;
    private final Screen screen;

	public static void main(String[] args) {
			BattleShip game = new BattleShip();
			game.setupGame();
			game.playGame();
		}

    public BattleShip() {
        player1 = new Player("Player 1");
        player2 = new Player("Player 2");
        currentPlayer = player1;
        opponent = player2;
        gameOver = false;
        shipPlacer = new ShipPlacer();
        input = new Scanner(System.in);
        screen = new Screen();
    }

    // Sets up the game
    public void setupGame() {
        setupShips();
        System.out.println("Both players are ready!");
    }

    // Places ships for both players
    public void setupShips() {
        System.out.println("Player 1: Place your ships.");
        shipPlacer.placeAllShips(player1.getShipBoard());
        
        
        screen.clearScreenCommand();

        System.out.println("Player 2: Place your ships.");
        shipPlacer.placeAllShips(player2.getShipBoard());
    }
    
    public void playGame(){
        while (!gameOver) {
            takeTurn();
            checkGameOver();
            if (!gameOver) {
                // Switch players
                if (currentPlayer == player1) {
                    currentPlayer = player2;
                    opponent = player1;
                } else {
                    currentPlayer = player1;
                    opponent = player2;
                }
            }
        }
        displayWinner();
    }
  
    // Handles one player's turn
    public void takeTurn() {
        screen.clearScreenCommand();
        System.out.println(currentPlayer.getName() + "'s Turn");

        // Display current player's boards
        System.out.println("YOUR SHIPS:");
        screen.displayBoard(currentPlayer.getShipBoard().getBoard());

        System.out.println("\nYOUR GUESSES:");
        screen.displayBoard(currentPlayer.getGuessBoard().getBoard());

        // Get attack coordinates
        int[] coordinates = getCoordinates();

        int row = coordinates[0];
        int col = coordinates[1];

        // Process attack
        processAttack(currentPlayer, opponent, row, col);

        // Display updated boards
        System.out.println("\nUPDATED GUESS BOARD:");
        screen.displayBoard(currentPlayer.getGuessBoard().getBoard());

        System.out.println("\nUPDATED SHIP BOARD:");
        screen.displayBoard(currentPlayer.getShipBoard().getBoard());

        // Pause before the next player's turn
        screen.pause();
    }

    // Gets attack coordinates from the current player
    public int[] getCoordinates() {
        while (true) {
            System.out.print("\nEnter coordinates (example: B5): ");
            String coordinate = input.nextLine().trim().toUpperCase();

			String rowNum = coordinate.substring(0,1);
			int row = 0;
			// 1 Higher than their index because in the game, it -1 for the rows
			if(rowNum.charAt(0) == 'A') {row = 0;}
			if(rowNum.charAt(0) == 'B') {row = 1;}
			if(rowNum.charAt(0) == 'C') {row = 2;}
			if(rowNum.charAt(0) == 'D') {row = 3;}
			if(rowNum.charAt(0) == 'E') {row = 4;}
			if(rowNum.charAt(0) == 'F') {row = 5;}
			if(rowNum.charAt(0) == 'G') {row = 6;}
			if(rowNum.charAt(0) == 'H') {row = 7;}
			if(rowNum.charAt(0) == 'I') {row = 8;}
			if(rowNum.charAt(0) == 'J') {row = 9;}
            int col = Integer.parseInt(coordinate.substring(1));
            
            // Check if coordinates are within the board
            if (row < 0 || row >= 10 || col < 0 || col >= 10) {
                System.out.println("Invalid coordinates. Try again.");
                continue;
            }

            // Check if location has already been attacked
            if (currentPlayer.getGuessBoard().hasBeenAttacked(row, col)) {
                System.out.println("You already attacked that location!");
                continue;
            }
            return new int[]{row, col};
		}
     }
        

    // Processes an attack and updates both boards
    public void processAttack(Player attacker, Player defender, int row, int col) {
        // Check the defender's ShipBoard
        char result = defender.getShipBoard().receiveAttack(row, col);

        // Update attacker's GuessBoard
        attacker.getGuessBoard().updateBoard(row, col, result);

        // Display result
        if (result == 'X') {
            System.out.println("\nHIT!");
            defender.addHitRecieved();
        } else {
            System.out.println("\nMISS!");
        }
    }

    // Checks whether someone has won
    public void checkGameOver() {
        if (player1.hasLost() || player2.hasLost()) {
            gameOver = true;
        }
    }

    // Announces the winner
    public void displayWinner() {
        if (player1.hasLost()) {
            System.out.println("PLAYER 2 WINS!");
        } else {
            System.out.println("PLAYER 1 WINS!");
        }
    }
}
