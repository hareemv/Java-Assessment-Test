package com.robotsimulator.model;

import java.util.Objects;

/*
 * A simple (row, col) pair representing where something is on the table.
 *
 * Immutable on purpose: move() returns a *new* Position instead of changing
 * this one, so the robot can safely check a candidate position before committing.
 *
 * The grid origin (0,0) is at the top-left. Rows grow downward, columns grow right.
 */
public final class Position {

    private final int row;
    private final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /** Returns a new position one step away in the given direction. */
    public Position move(Direction direction) {
        return new Position(row + direction.getRowDelta(), col + direction.getColDelta());
    }

    // equals and hashCode based on row + col so positions work correctly in collections

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return row == position.row && col == position.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    /** Format: "row col", e.g. "3 2" */
    @Override
    public String toString() {
        return row + " " + col;
    }
}
