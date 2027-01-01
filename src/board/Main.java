package board;

import java.time.Duration;
import java.util.Random;

/**
 * Sets up the one-player simulation and starts it.
 */
public class Main {

    public static void main(String[] args) {
        Board board = new Board();
        placeShips(board);

        Game game = new Game(board, new ShotGenerator(new Random()), new ConsoleView(), Duration.ofMillis(50));
        game.play();
    }

    private static void placeShips(Board board) {
        board.placeShipOnBoard(new GamePiece(1, ShipType.BATTLESHIP), new Coordinates(0, 0), Orientation.V);
        board.placeShipOnBoard(new GamePiece(2, ShipType.CARRIER), new Coordinates(2, 3), Orientation.H);
        board.placeShipOnBoard(new GamePiece(3, ShipType.SUBMARINE), new Coordinates(3, 8), Orientation.V);
        board.placeShipOnBoard(new GamePiece(4, ShipType.CRUISER), new Coordinates(5, 5), Orientation.H);
        board.placeShipOnBoard(new GamePiece(5, ShipType.DESTROYER), new Coordinates(8, 8), Orientation.H);
    }
}
