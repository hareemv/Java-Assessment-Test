package com.robotsimulator.model;

/**
 * Represents the four cardinal directions a robot can face.
 * Provides methods to rotate clockwise (right) and counter-clockwise (left).
 */
public enum Direction {

    NORTH("N", -1, 0),
    EAST("E", 0, 1),
    SOUTH("S", 1, 0),
    WEST("W", 0, -1);

    private final String abbreviation;
    private final int rowDelta;
    private final int colDelta;

    /**
     * The directions are ordered clockwise: N -> E -> S -> W.
     */
    private static final Direction[] CLOCKWISE_ORDER = { NORTH, EAST, SOUTH, WEST };

    Direction(String abbreviation, int rowDelta, int colDelta) {
        this.abbreviation = abbreviation;
        this.rowDelta = rowDelta;
        this.colDelta = colDelta;
    }

    /**
     * @return the single-letter abbreviation for this direction (N, E, S, W).
     */
    public String getAbbreviation() {
        return abbreviation;
    }

    /**
     * @return the row delta when moving one step in this direction.
     *         Negative means moving up (toward row 0), positive means moving down.
     */
    public int getRowDelta() {
        return rowDelta;
    }

    /**
     * @return the column delta when moving one step in this direction.
     *         Negative means moving left (toward col 0), positive means moving right.
     */
    public int getColDelta() {
        return colDelta;
    }

    /**
     * Rotates 90 degrees clockwise.
     *
     * @return the direction after rotating right.
     */
    public Direction rotateRight() {
        int currentIndex = ordinalInClockwise();
        return CLOCKWISE_ORDER[(currentIndex + 1) % CLOCKWISE_ORDER.length];
    }

    /**
     * Rotates 90 degrees counter-clockwise.
     *
     * @return the direction after rotating left.
     */
    public Direction rotateLeft() {
        int currentIndex = ordinalInClockwise();
        return CLOCKWISE_ORDER[(currentIndex + CLOCKWISE_ORDER.length - 1) % CLOCKWISE_ORDER.length];
    }

    /**
     * Parses a single-character string into a Direction.
     *
     * @param abbreviation one of "N", "E", "S", "W" (case-insensitive).
     * @return the corresponding Direction.
     * @throws IllegalArgumentException if the abbreviation is not recognized.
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
