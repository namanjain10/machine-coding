package org.example.utils;

import org.example.models.Board;
import org.example.models.Ladder;
import org.example.models.Snake;

import java.util.List;

import static org.example.utils.CollectionUtils.nullSafeList;

public class BoardUtil {

    private BoardUtil() {
    }

    public static Board getDefaultBoard() {
        var board = new Board(100);
        board.setSnakes(
                List.of(new Snake(23, 3),
                        new Snake(30, 10),
                        new Snake(39, 20),
                        new Snake(47, 26),
                        new Snake(56, 36),
                        new Snake(71, 9),
                        new Snake(78, 24),
                        new Snake(86, 66),
                        new Snake(92, 37),
                        new Snake(98, 79)));
        board.setLadders(
                List.of(new Ladder(13, 27),
                        new Ladder(16, 46),
                        new Ladder(28, 32),
                        new Ladder(33, 49),
                        new Ladder(42, 63),
                        new Ladder(53, 87),
                        new Ladder(62, 80),
                        new Ladder(72, 90),
                        new Ladder(85, 95)));
        return board;
    }

    public static int updatePositionIfSnakeOrLadderEmerges(Board board,
                                                           int finalPosition) {
        if (board == null) {
            return finalPosition;
        }
        var snakeFound = nullSafeList(board.getSnakes()).stream()
                .filter(snake -> snake.getStart() == finalPosition)
                .findAny();
        if (snakeFound.isPresent()) {
            var end = snakeFound.get()
                    .getEnd();
            System.out.println("Found snake at " + finalPosition + " sliding to " + end);
            return end;
        }
        var ladderFound = nullSafeList(board.getLadders()).stream()
                .filter(ladder -> ladder.getStart() == finalPosition)
                .findAny();
        if (ladderFound.isPresent()) {
            var end = ladderFound.get()
                    .getEnd();
            System.out.println("Found ladder at " + finalPosition + " moving up to " + end);
            return end;
        }
        return finalPosition;
    }
}
