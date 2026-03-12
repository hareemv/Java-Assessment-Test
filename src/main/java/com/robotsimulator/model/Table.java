package com.robotsimulator.model;

/**
 * Represents the table (grid) on which the robot moves.
 * The table is a rectangular grid defined by rows and columns.
 * The upper-left corner has coordinate (0, 0).
 */
public class Table {

    private final int rows;
    private final int cols;

    /**
     * Creates a new Table with the specified dimensions.
     *
     * @param rows the number of rows (must be positive).
     * @param cols the number of columns (must be positive).
     * @throws IllegalArgumentException if rows or cols are not positive.
     */
    public Table(int rows, int cols) {
        if (rows <= 0 || cols <= 0) {
            throw new IllegalArgumentException(
                    "Table dimensions must be positive. Got: rows=" + rows + ", cols=" + cols);
        }
        this.rows = rows;
        this.cols = cols;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    /**
     * Checks whether the given position is within the bounds of this table.
     *
     * @param position the position to check.
     * @return true if the position is on the table, false otherwise.
     */
    public boolean isWithinBounds(Position position) {
        return position.getRow() >= 0
                && position.getRow() < rows
                && position.getCol() >= 0
                && position.getCol() < cols;
    }

    @Override
    public String toString() {
        return "Table[" + rows + " x " + cols + "]";
    }
}
