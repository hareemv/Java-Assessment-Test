package com.robotsimulator.model;

/**
 * Represents the available commands that can be issued to a robot.
 */
public enum Command {

    /** Move forward one tile in the current direction. */
    MOVE('M'),

    /** Rotate 90 degrees clockwise (to the right). */
    ROTATE_RIGHT('R'),

    /** Rotate 90 degrees counter-clockwise (to the left). */
    ROTATE_LEFT('L');

    private final char code;

    Command(char code) {
        this.code = code;
    }

    public char getCode() {
        return code;
    }

    /**
     * Parses a single character into a Command.
     *
     * @param code the command character ('M', 'R', or 'L', case-insensitive).
     * @return the corresponding Command.
     * @throws IllegalArgumentException if the character is not a valid command.
     */
    public static Command fromChar(char code) {
        char upper = Character.toUpperCase(code);
        for (Command command : values()) {
            if (command.code == upper) {
                return command;
            }
        }
        throw new IllegalArgumentException("Unknown command character: '" + code + "'. "
                + "Valid commands are: M (Move), R (Rotate Right), L (Rotate Left).");
    }
}
