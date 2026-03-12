package com.robotsimulator.model;

import java.util.Objects;

/**
 * Represents a position on the table grid defined by a row and column.
 * This is an immutable value object.
 */
public final class Position {

    private final int row;
    private final int col;

    /**
     * Creates a new Position.
     *
     * @param row the row index (0-based, 0 is top).
     * @param col the column index (0-based, 0 is left).
     */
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

    /**
     * Returns a new Position moved one step in the given direction.
     *
     * @param direction the direction to move.
     * @return a new Position offset by the direction's delta.
     */
    public Position move(Direction direction) {
        return new Position(row + direction.getRowDelta(), col + direction.getColDelta());
    }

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

    @Override
    public String toString() {
        return row + " " + col;
    }
}
