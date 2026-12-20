public class Screen{
    public Screen(){}

	// Given Method from the lab
    public static void clearScreenCommand() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
			// If it fails, it just print 100 blank lines
			for(var i = 0; i < 100; i++){System.out.println(); }
            System.out.println("Could not clear terminal: " + e.getMessage());
        }
    }

	// Given Method from the lab

    public static void pause() {
		try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

	// Method used to display GuessBoards and ShipBoards
    public void displayBoard(char[][] board) {
        int size = board.length;
        System.out.print("    ");
        for (int col = 0; col < size; col++) {
            System.out.print(col + "  ");
        }

        // Board display with row labels
        System.out.println();
        for (int row = 0; row < size; row++) {
			//  ('A' + row) means it will print A, then next line B, then C, then D, etc
            System.out.print((char) ('A' + row) + "  ");
            for (int col = 0; col < size; col++) {
                System.out.print(" " + board[row][col] + " ");
            }
            System.out.println();
        }
    }
}

