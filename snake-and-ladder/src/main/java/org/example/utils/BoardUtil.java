package org.example.utils;

import org.example.models.Board;
import org.example.models.BoardEntity;
import org.example.models.Ladder;
import org.example.models.Snake;

import java.util.List;

public class BoardUtil {

    private BoardUtil() {
    }

    public static Board getDefaultBoard() {
        var board = new Board(100);
        board.setSnakes(List.of(new Snake(40, 12), new Snake(22, 9), new Snake(63, 51)));
        board.setLadders(List.of(new Ladder(4, 15), new Ladder(19, 38)));
        return board;
    }

    public static int checkIfSnakeOrLadderIsThere(Board board,
                                                  int finalPosition) {
        var snakeFound = board.getSnakes().stream()
                .filter(snake -> snake.getStart() == finalPosition)
                .findAny();
        if (snakeFound.isPresent()) {
            return snakeFound.get()
                    .getEnd();
        }
        var ladderFound = board.getLadders().stream()
                .filter(ladder -> ladder.getStart() == finalPosition)
                .findAny();
        return ladderFound.map(BoardEntity::getEnd).orElse(finalPosition);
    }
}
