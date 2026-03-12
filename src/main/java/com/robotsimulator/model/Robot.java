package com.robotsimulator.model;

/*
 * The robot that lives on a Table.
 *
 * It keeps track of where it is and which way it's facing.
 * You feed it commands (move, turn left, turn right) and it updates its state.
 * If a move would take it off the table, it just ignores it and stays put.
 */
public class Robot {

    private Position position;     // where the robot currently is
    private Direction direction;   // which way it's facing
    private final Table table;     // the grid it's on (needed for boundary checks)

    /** Makes sure the robot starts inside the table. */
    public Robot(Position position, Direction direction, Table table) {
        if (!table.isWithinBounds(position)) {
            throw new IllegalArgumentException(
                    "Initial position " + position + " is outside the table bounds " + table + ".");
        }
        this.position = position;
        this.direction = direction;
        this.table = table;
    }

    public Position getPosition() {
        return position;
    }

    public Direction getDirection() {
        return direction;
    }

    /** Runs one command: move forward, turn right, or turn left. */
    public void execute(Command command) {
        switch (command) {
            case MOVE -> moveForward();
            case ROTATE_RIGHT -> direction = direction.rotateRight();
            case ROTATE_LEFT -> direction = direction.rotateLeft();
        }
    }

    /*
     * Try to move one step forward. If that would put us off the table,
     * we just don't move. No error, no fuss.
     */
    private void moveForward() {
        Position newPosition = position.move(direction);
        if (table.isWithinBounds(newPosition)) {
            position = newPosition;
        }
    }

    /** Returns something like "3 2 E" (row, col, direction). */
    public String getState() {
        return position.getRow() + " " + position.getCol() + " " + direction.getAbbreviation();
    }

    @Override
    public String toString() {
        return "Robot[" + getState() + "]";
    }
}
