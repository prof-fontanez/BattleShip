package board;

import java.time.Duration;

/**
 * Runs the simulation: takes the turns, and ends the game once all the ships are sunk.
 */
public class Game {
    private final Board board;
    private final ShotGenerator shotGenerator;
    private final ConsoleView view;
    private final Duration pauseBetweenTurns;

    public Game(Board board, ShotGenerator shotGenerator, ConsoleView view, Duration pauseBetweenTurns) {
        this.board = board;
        this.shotGenerator = shotGenerator;
        this.view = view;
        this.pauseBetweenTurns = pauseBetweenTurns;
    }

    /**
     * Plays the game from start to finish.
     */
    public void play() {
        view.showBoard(board);
        while (!board.allShipsSunk()) {
            takeTurn();
            pause();
        }
        view.showGameOver();
    }

    private void takeTurn() {
        Coordinates shot = shotGenerator.nextShot();
        ShotResult result = board.move(shot);
        view.showShot(shot, result);
        if (result instanceof ShotResult.Hit || result instanceof ShotResult.Sunk) {
            view.showBoard(board);
        }
    }

    private void pause() {
        try {
            Thread.sleep(pauseBetweenTurns);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("The game was interrupted", e);
        }
    }
}
