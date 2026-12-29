package org.example.models;

public class Ladder extends BoardEntity {

    public Ladder(int start,
                  int end) {
        super(start, end);
    }

    @Override
    void validate(int start, int end) {
        if (start > end) {
            throw new IllegalArgumentException("start should be smaller than end in case of a ladder");
        }
    }

    @Override
    public String toString() {
        return "Ladder{" + super.toString() + "}\n";
    }
}
