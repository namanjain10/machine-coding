package org.example.models;

public abstract class BoardEntity {

    private final int start;
    private final int end;

    protected BoardEntity(int start,
                          int end) {
        validate(start, end);
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public int getEnd() {
        return end;
    }

    abstract void validate(int start, int end);

    @Override
    public String toString() {
        return "BoardEntity{" +
                "start=" + start +
                ", end=" + end +
                '}';
    }
}
