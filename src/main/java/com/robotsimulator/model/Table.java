package com.robotsimulator.model;

/*
 * The grid the robot walks on.
 *
 * It's basically just a width and height (rows x cols), with the origin (0,0)
 * in the top-left corner. The main job of this class is boundary checking —
 * making sure the robot doesn't walk off the edge.
 */
public class Table {

    private final int rows;
    private final int cols;

    /** Both dimensions must be at least 1. */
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

    /** Checks if the position falls within the grid boundaries. */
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
