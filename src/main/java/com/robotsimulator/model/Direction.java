package com.robotsimulator.model;

/*
 * The four cardinal directions the robot can face.
 *
 * Each direction knows its own abbreviation ("N", "E", etc.) and the row/column
 * deltas for moving one step. Rotation is handled by looking up the current
 * position in a clockwise array and shifting the index.
 */
public enum Direction {

    NORTH("N", -1, 0),   // moving north means row goes down by 1
    EAST("E", 0, 1),     // moving east means col goes up by 1
    SOUTH("S", 1, 0),    // moving south means row goes up by 1
    WEST("W", 0, -1);    // moving west means col goes down by 1

    private final String abbreviation; // "N", "E", "S", or "W"
    private final int rowDelta;        // how much the row changes when we move this way
    private final int colDelta;        // how much the col changes when we move this way

    // arranged clockwise so we can rotate by shifting the index
    private static final Direction[] CLOCKWISE_ORDER = { NORTH, EAST, SOUTH, WEST };

    Direction(String abbreviation, int rowDelta, int colDelta) {
        this.abbreviation = abbreviation;
        this.rowDelta = rowDelta;
        this.colDelta = colDelta;
    }

    /**
     * @return single-letter abbreviation like "N" or "E"
     */
    public String getAbbreviation() {
        return abbreviation;
    }

    /** Row change for one step in this direction. Negative = up, positive = down. */
    public int getRowDelta() {
        return rowDelta;
    }

    /** Column change for one step in this direction. Negative = left, positive = right. */
    public int getColDelta() {
        return colDelta;
    }

    /** Turn 90 degrees clockwise (e.g. N -> E -> S -> W -> N). */
    public Direction rotateRight() {
        int currentIndex = ordinalInClockwise();
        return CLOCKWISE_ORDER[(currentIndex + 1) % CLOCKWISE_ORDER.length];
    }

    /** Turn 90 degrees counter-clockwise (e.g. N -> W -> S -> E -> N). */
    public Direction rotateLeft() {
        int currentIndex = ordinalInClockwise();
        return CLOCKWISE_ORDER[(currentIndex + CLOCKWISE_ORDER.length - 1) % CLOCKWISE_ORDER.length];
    }

    /**
     * Parses "N", "E", "S", or "W" (case-insensitive) into the matching Direction.
     * Throws if the input doesn't match any known direction.
     */
    public static Direction fromAbbreviation(String abbreviation) {
        for (Direction direction : values()) {
            if (direction.abbreviation.equalsIgnoreCase(abbreviation)) {
                return direction;
            }
        }
        throw new IllegalArgumentException("Unknown direction abbreviation: '" + abbreviation + "'. "
                + "Valid values are: N (North), E (East), S (South), W (West).");
    }

    // finds this direction's index in the clockwise array (used for rotation math)
    private int ordinalInClockwise() {
        for (int i = 0; i < CLOCKWISE_ORDER.length; i++) {
            if (CLOCKWISE_ORDER[i] == this) {
                return i;
            }
        }
        throw new IllegalStateException("Direction not found in clockwise order: " + this);
    }

    @Override
    public String toString() {
        return abbreviation;
    }
}
