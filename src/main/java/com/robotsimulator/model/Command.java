package com.robotsimulator.model;

/*
 * The three commands a robot can receive:
 *   M - move forward one tile
 *   R - rotate 90 degrees clockwise
 *   L - rotate 90 degrees counter-clockwise
 *
 * Use fromChar() to convert an input character into a Command.
 */
public enum Command {

    MOVE('M'),
    ROTATE_RIGHT('R'),
    ROTATE_LEFT('L');

    private final char code;

    Command(char code) {
        this.code = code;
    }

    public char getCode() {
        return code;
    }

    /**
     * Converts a character like 'M', 'R', or 'L' into the matching Command.
     * Case-insensitive. Throws if the character isn't recognized.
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
