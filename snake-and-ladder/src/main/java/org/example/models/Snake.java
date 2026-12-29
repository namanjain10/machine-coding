package org.example.models;

public class Snake extends BoardEntity {

    public Snake(int start,
                 int end) {
        super(start, end);
    }

    @Override
    void validate(int start, int end) {
        if (start < end) {
            throw new IllegalArgumentException("start should be greater than end in case of a snake!!");
        }
    }

    @Override
    public String toString() {
        return "Snake{" + super.toString() + "}\n";
    }
}
