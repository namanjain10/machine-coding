package org.example.models;

import java.util.List;

public class Board {
    private int maxNumber;
    private List<Snake> snakes;
    private List<Ladder> ladders;

    public Board(int maxNumber) {
        this.maxNumber = maxNumber;
    }

    public Board(int maxNumber, List<Snake> snakes, List<Ladder> ladders) {
        this.maxNumber = maxNumber;
        this.snakes = snakes;
        this.ladders = ladders;
        validate();
    }

    public void setLadders(List<Ladder> ladders) {
        this.ladders = ladders;
        validate();
    }

    public void setSnakes(List<Snake> snakes) {
        this.snakes = snakes;
        validate();
    }

    public void setMaxNumber(int maxNumber) {
        this.maxNumber = maxNumber;
    }

    public int getMaxNumber() {
        return maxNumber;
    }

    public List<Snake> getSnakes() {
        return snakes;
    }

    public List<Ladder> getLadders() {
        return ladders;
    }

    private void validate() {
        // todo: add validation that single number can host max either 1 snake or 1 ladder
    }

    @Override
    public String toString() {
        return "Board{" +
                "maxNumber=" + maxNumber +
                ",\n snakes=" + snakes +
                ",\n ladders=" + ladders +
                '}';
    }
}
