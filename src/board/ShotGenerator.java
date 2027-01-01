package board;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/**
 * Generates the computer's shots: every coordinate on the board once, in random order.
 */
public class ShotGenerator {
    private final Deque<Coordinates> shots;

    /**
     * @param random The source of randomness. Use one with a fixed seed to get the same shots every time.
     */
    public ShotGenerator(Random random) {
        List<Coordinates> allCoordinates = new ArrayList<>();
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                allCoordinates.add(new Coordinates(row, col));
            }
        }
        Collections.shuffle(allCoordinates, random);
        shots = new ArrayDeque<>(allCoordinates);
    }

    /**
     * @return The next coordinates to call
     * @throws java.util.NoSuchElementException if every coordinate was already used
     */
    public Coordinates nextShot() {
        return shots.removeFirst();
    }
}
