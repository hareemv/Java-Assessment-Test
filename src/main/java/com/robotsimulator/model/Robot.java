package com.robotsimulator.model;

/**
 * Represents a robot that can move on a table grid.
 * The robot has a position and a facing direction, and can execute commands
 * while respecting the table boundaries.
 */
public class Robot {

    private Position position;
    private Direction direction;
    private final Table table;

    /**
     * Creates a new Robot on the specified table.
     *
     * @param position  the initial position of the robot.
     * @param direction the initial facing direction of the robot.
     * @param table     the table on which the robot operates.
     * @throws IllegalArgumentException if the initial position is outside the table.
     */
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

    /**
     * Executes a single command.
     *
     * @param command the command to execute.
     */
    public void execute(Command command) {
        switch (command) {
            case MOVE -> moveForward();
            case ROTATE_RIGHT -> direction = direction.rotateRight();
            case ROTATE_LEFT -> direction = direction.rotateLeft();
        }
    }

    /**
     * Moves the robot forward one tile in its current facing direction.
     * If the resulting position would be outside the table, the robot stays in place.
     */
    private void moveForward() {
        Position newPosition = position.move(direction);
        if (table.isWithinBounds(newPosition)) {
            position = newPosition;
        }
        // If out of bounds, the robot simply stays where it is.
    }

    /**
     * Returns the robot's current state as a formatted string: "row col direction".
     *
     * @return the robot state string, e.g. "3 2 E".
     */
    public String getState() {
        return position.getRow() + " " + position.getCol() + " " + direction.getAbbreviation();
    }

    @Override
    public String toString() {
        return "Robot[" + getState() + "]";
    }
}
