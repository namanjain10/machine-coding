package org.example.models;

import java.util.Map;

public class Board {
    private int maxNumber;
    private Map<Integer, Snake> snakes;
    private Map<Integer, Ladder> ladders;

    public Board(int maxNumber) {
        this.maxNumber = maxNumber;
    }

    public Board(int maxNumber,
                 Map<Integer, Snake> snakes,
                 Map<Integer, Ladder> ladders) {
        this.maxNumber = maxNumber;
        this.snakes = snakes;
        this.ladders = ladders;
        validate();
    }

    public void setLadders(Map<Integer, Ladder> ladders) {
        this.ladders = ladders;
        validate();
    }

    public void setSnakes(Map<Integer, Snake> snakes) {
        this.snakes = snakes;
        validate();
    }

    public void setMaxNumber(int maxNumber) {
        this.maxNumber = maxNumber;
    }

    public int getMaxNumber() {
        return maxNumber;
    }

    public Map<Integer, Snake> getSnakes() {
        return snakes;
    }

    public Map<Integer, Ladder> getLadders() {
        return ladders;
    }

    private void validate() {
        validateSameBlock();
        // todo: add validation if cyclic dependency
    }

    private void validateSameBlock() {
        if (snakes == null || snakes.isEmpty() || ladders == null || ladders.isEmpty()) {
            return;
        }
        snakes.keySet().forEach(snake -> {
            if (ladders.containsKey(snake)) {
                throw new IllegalArgumentException("Both snake and ladder can't start from a single block!! " + snake);
            }
        });
    }

    public int getUpdatedPosition(int initPosition) {
        int newPosition = initPosition;
        boolean noSnake = false;
        boolean noLadder = false;
        while (!noLadder || !noSnake) {
            var newSnakePosition = snakeFound(newPosition);
            if (newSnakePosition != newPosition) {
                noSnake = false;
                newPosition = newSnakePosition;
                continue;
            } else {
                noSnake = true;
            }
            var newLadderPosition = ladderFound(newPosition);
            if (newLadderPosition != newPosition) {
                noLadder = false;
                newPosition = newLadderPosition;
            } else {
                noLadder = true;
            }
        }
        return initPosition;
    }

    private int snakeFound(int position) {
        var snakeFound = snakes.get(position);
        if (snakeFound != null) {
            var end = snakeFound.getEnd();
            System.out.println("Found snake at " + position + " sliding to " + end);
            return end;
        }
        return position;
    }

    private int ladderFound(int position) {
        var ladderFound = ladders.get(position);
        if (ladderFound != null) {
            var end = ladderFound.getEnd();
            System.out.println("Found ladder at " + position + " moving up to " + end);
            return end;
        }
        return position;
    }

    @Override
    public String toString() {
        return "Board{" + maxNumber +
                ",snakes=" + snakes +
                ",\n ladders=" + ladders +
                "}\n";
    }
}
