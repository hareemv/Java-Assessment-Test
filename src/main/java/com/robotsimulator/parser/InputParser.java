package com.robotsimulator.parser;

import com.robotsimulator.model.Command;
import com.robotsimulator.model.Direction;
import com.robotsimulator.model.Position;
import com.robotsimulator.model.Table;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Parses the simulation input from text or a file.
 * <p>
 * Expected input format (3 lines):
 * <pre>
 *   5 5           // Table size: rows columns
 *   1 2 N         // Robot initial position: row column direction
 *   MRMLRMM       // Sequence of movement commands
 * </pre>
 * Lines may optionally contain trailing comments starting with "//".
 */
public class InputParser {

    private Table table;
    private Position initialPosition;
    private Direction initialDirection;
    private List<Command> commands;

    /**
     * Parses input from a file path.
     *
     * @param filePath the path to the input file.
     * @return this InputParser instance (for method chaining).
     * @throws IOException              if the file cannot be read.
     * @throws IllegalArgumentException if the file content is invalid.
     */
    public InputParser parseFile(Path filePath) throws IOException {
        String content = Files.readString(filePath);
        return parseText(content);
    }

    /**
     * Parses input from a text string.
     *
     * @param text the input text containing 3 lines.
     * @return this InputParser instance (for method chaining).
     * @throws IllegalArgumentException if the text is invalid.
     */
    public InputParser parseText(String text) {
        List<String> lines = text.lines()
                .map(this::stripComment)
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .toList();

        if (lines.size() < 3) {
            throw new IllegalArgumentException(
                    "Input must contain at least 3 non-empty lines (table size, robot position, commands). "
                            + "Got " + lines.size() + " line(s).");
        }

        parseTableSize(lines.get(0));
        parseRobotPosition(lines.get(1));
        parseCommands(lines.get(2));

        return this;
    }

    /**
     * Strips inline comments (anything after "//") from a line.
     */
    private String stripComment(String line) {
        int commentIndex = line.indexOf("//");
        return commentIndex >= 0 ? line.substring(0, commentIndex) : line;
    }

    /**
     * Parses the table size line: "rows cols".
     */
    private void parseTableSize(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length < 2) {
            throw new IllegalArgumentException(
                    "Table size line must contain two numbers (rows and columns). Got: '" + line + "'.");
        }
        try {
            int rows = Integer.parseInt(parts[0]);
            int cols = Integer.parseInt(parts[1]);
            this.table = new Table(rows, cols);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Table size values must be integers. Got: '" + line + "'.", e);
        }
    }

    /**
     * Parses the robot position line: "row col direction".
     */
    private void parseRobotPosition(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length < 3) {
            throw new IllegalArgumentException(
                    "Robot position line must contain three values (row, column, direction). Got: '" + line + "'.");
        }
        try {
            int row = Integer.parseInt(parts[0]);
            int col = Integer.parseInt(parts[1]);
            this.initialPosition = new Position(row, col);
            this.initialDirection = Direction.fromAbbreviation(parts[2]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Robot position row and column must be integers. Got: '" + line + "'.", e);
        }
    }

    /**
     * Parses the command sequence string into a list of Command objects.
     */
    private void parseCommands(String line) {
        String commandString = line.trim();
        this.commands = new ArrayList<>();
        for (char c : commandString.toCharArray()) {
            commands.add(Command.fromChar(c));
        }
    }

    public Table getTable() {
        return table;
    }

    public Position getInitialPosition() {
        return initialPosition;
    }

    public Direction getInitialDirection() {
        return initialDirection;
    }

    public List<Command> getCommands() {
        return List.copyOf(commands);
    }
}
