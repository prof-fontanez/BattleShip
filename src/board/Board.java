package board;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The game board. Uses a {@link java.util.Map} to store the coordinates for the game pieces (ships), and keeps track of
 * the coordinates that were called.
 * <p>
 * The board only knows where the ships are and what was hit. It doesn't print anything, and it doesn't know about turns:
 * see {@link ConsoleView} and {@link Game} for those.
 */
public class Board {
    public static final int SIZE = 10;

    private final Map<Coordinates, GamePiece> gamePieceMap = new HashMap<>();
    private final Set<Coordinates> calledCoordinates = new HashSet<>();
    private final char[][] matrix = new char[SIZE][SIZE];

    /**
     * Creates an empty board. To start a new game, create a new board.
     */
    public Board() {
        for (char[] row : matrix) {
            Arrays.fill(row, '.');
        }
    }

    /**
     * Places a ship on the board. Calculates all the coordinates based on the ship's size and orientation on the
     * board. The row (for vertical orientation) or column (for horizontal) value will be incremented by one for each
     * remaining part of the ship. For example, for coordinate (0, 0) and VERTICAL orientation, the rest of the
     * coordinates for a ship of size 4 will be (1, 0), (2, 0), and (3, 0).
     * <p>
     * All the coordinates are verified before the ship is placed, so a ship that doesn't fit leaves the board as it was.
     *
     * @param ship        The game piece
     * @param coordinates The coordinates of the piece's HEAD.
     * @param orientation The direction in which the rest of the piece goes
     * @throws IllegalArgumentException if any part of the ship is off the board or on top of another ship
     */
    public void placeShipOnBoard(GamePiece ship, Coordinates coordinates, Orientation orientation) {
        List<Coordinates> shipCoordinates = new ArrayList<>();
        for (int i = 0; i < ship.type().getSize(); i++) {
            Coordinates next = new Coordinates(
                    coordinates.row() + i * orientation.getRowStep(),
                    coordinates.col() + i * orientation.getColStep());
            verifyPiecePlacement(next, ship);
            shipCoordinates.add(next);
        }

        for (Coordinates next : shipCoordinates) {
            gamePieceMap.put(next, ship);
            matrix[next.row()][next.col()] = (char) (ship.id() + '0');
        }
    }

    /**
     * See if a move is either a hit or a miss.
     * <p>
     * For a hit, it also checks to see if the ship that was hit is sunk. Calling the same coordinates again leaves the
     * board as it was. It is up to the caller to decide what a repeated call means for the player's turn.
     *
     * @param coordinates The coordinates given by the player for that turn
     * @return What happened at those coordinates
     */
    public ShotResult move(Coordinates coordinates) {
        if (calledCoordinates.contains(coordinates)) {
            return new ShotResult.AlreadyCalled();
        }

        GamePiece ship = gamePieceMap.get(coordinates);
        matrix[coordinates.row()][coordinates.col()] = ship == null ? 'o' : '*';
        calledCoordinates.add(coordinates);

        if (ship == null) {
            return new ShotResult.Miss();
        }

        gamePieceMap.remove(coordinates);
        return gamePieceMap.containsValue(ship) ? new ShotResult.Hit() : new ShotResult.Sunk(ship.type());
    }

    /**
     * @return true when no part of any ship is left
     */
    public boolean allShipsSunk() {
        return gamePieceMap.isEmpty();
    }

    /**
     * @param coordinates The coordinates to look at
     * @return The ship's ID for a ship that wasn't hit there, '*' for a hit, 'o' for a miss, or '.' for open water
     */
    public char symbolAt(Coordinates coordinates) {
        return matrix[coordinates.row()][coordinates.col()];
    }

    private void verifyPiecePlacement(Coordinates coordinates, GamePiece ship) {
        if (!isOnBoard(coordinates)) {
            throw new IllegalArgumentException(coordinates + " of ship ID " + ship.id() + " is off the board. Try another set of coordinates");
        }
        if (gamePieceMap.containsKey(coordinates)) {
            throw new IllegalArgumentException(coordinates + " of ship ID " + ship.id() + " already taken by another ship. Try another set of coordinates");
        }
    }

    private boolean isOnBoard(Coordinates coordinates) {
        return coordinates.row() >= 0 && coordinates.row() < SIZE
                && coordinates.col() >= 0 && coordinates.col() < SIZE;
    }
}
