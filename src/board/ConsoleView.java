package board;

/**
 * Shows the game on the console. This is the only class that prints.
 */
public class ConsoleView {

    /**
     * Shows the outcome of a shot.
     *
     * @param coordinates The coordinates that were called
     * @param result      What happened at those coordinates
     */
    public void showShot(Coordinates coordinates, ShotResult result) {
        System.out.println(describe(coordinates, result));
    }

    /**
     * Shows the whole board, including the ships that weren't hit yet.
     *
     * @param board The board to show
     */
    public void showBoard(Board board) {
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                System.out.print(board.symbolAt(new Coordinates(row, col)) + " ");
            }
            System.out.println();
        }
    }

    public void showGameOver() {
        System.out.println("You win! Game over.");
    }

    private String describe(Coordinates coordinates, ShotResult result) {
        String coordStr = "coordinates " + LetterCoord.getLetterValue(coordinates.row()) + (coordinates.col() + 1);

        return switch (result) {
            case ShotResult.Miss miss -> coordStr + " is a miss.";
            case ShotResult.Hit hit -> coordStr + " is a hit!";
            case ShotResult.Sunk sunk -> coordStr + " is a hit!" + System.lineSeparator()
                    + "You sank their " + sunk.ship().getPieceName();
            case ShotResult.AlreadyCalled alreadyCalled -> "Coordinate already called.";
        };
    }
}
