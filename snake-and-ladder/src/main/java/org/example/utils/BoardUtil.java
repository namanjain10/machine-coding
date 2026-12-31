package org.example.utils;

import org.example.models.Board;
import org.example.models.Ladder;
import org.example.models.Snake;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class BoardUtil {

    private BoardUtil() {
    }

    public static Board getDefaultBoard() {
        var board = new Board(100);
        board.setSnakes(
                Map.of(23, new Snake(23, 3),
                        30, new Snake(30, 10),
                        39, new Snake(39, 20),
                        47, new Snake(47, 26),
                        56, new Snake(56, 36),
                        71, new Snake(71, 9),
                        78, new Snake(78, 24),
                        86, new Snake(86, 66),
                        66, new Snake(92, 37),
                        98, new Snake(98, 79)));
        board.setLadders(
                Map.of(13, new Ladder(13, 27),
                        16, new Ladder(16, 46),
                        28, new Ladder(28, 32),
                        33, new Ladder(33, 49),
                        42, new Ladder(42, 63),
                        53, new Ladder(53, 87),
                        62, new Ladder(62, 80),
                        72, new Ladder(72, 90),
                        85, new Ladder(85, 95)));
        return board;
    }

    public static int getRandomDiceValue(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
}
