public class Player{
	private String name; 
	private ShipBoard shipBoard;
	private GuessBoard guessBoard;
	private Ship[] ships;
	int hitsRecieved;
	
	// Player constructor
	public Player(String name) {
		this.name = name;
		shipBoard = new ShipBoard();
		guessBoard = new GuessBoard();
		ships = new Ship[5];
		ships[0] = new Ship('C');
		ships[1] = new Ship('B');
		ships[2] = new Ship('R');
		ships[3] = new Ship('S');
		ships[4] = new Ship('D');
		hitsRecieved = 0;
	}
	
	// Returns the player's name
	public String getName(){
		return name;
	}
	
	// Returns the player's ShipBoard
    public ShipBoard getShipBoard() {
        return shipBoard;
    }

    // Returns the player's GuessBoard
    public GuessBoard getGuessBoard() {
        return guessBoard;
    }

	// Adds to the hits a player recieved, used to check if game over or not
	public void addHitRecieved(){
		hitsRecieved++;
	}
	
	// Checks if the player has lost. ends the game loop if lost
    public boolean hasLost() {
        return (hitsRecieved >= 17);
    }
   
	// Finds a ship using its symbol
    public Ship getShip(char symbol) {
        for (Ship ship : ships) {
            if (ship.getSymbol() == symbol) {
                return ship;
            }
        }
        return null;
    }

}
