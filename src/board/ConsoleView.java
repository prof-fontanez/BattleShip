package board;

/**
 * Turns the results of the game into text for the console.
 */
public class ConsoleView {

    /**
     * Describes the outcome of a shot.
     *
     * @param coordinates The coordinates that were called
     * @param result      What happened at those coordinates
     * @return The message to show to the player
     */
    public String describe(Coordinates coordinates, ShotResult result) {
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
