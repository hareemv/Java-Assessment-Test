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

/*
 * Reads the simulation input (either from a file or a raw string) and
 * splits it into the three pieces we need:
 *   1) table size       ->  e.g. "5 6"
 *   2) robot position   ->  e.g. "1 2 N"
 *   3) command string   ->  e.g. "MRMLRMM"
 *
 * Blank lines are skipped and "// comments" at the end of a line are stripped,
 * so the input files can be annotated without breaking anything.
 */
public class InputParser {

    private Table table;
    private Position initialPosition;
    private Direction initialDirection;
    private List<Command> commands;

    /** Reads the whole file and then delegates to parseText(). */
    public InputParser parseFile(Path filePath) throws IOException {
        String content = Files.readString(filePath);
        return parseText(content);
    }

    /**
     * Parses a multi-line string. Strips comments, trims whitespace,
     * drops blank lines, then expects at least 3 meaningful lines.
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

    // chops off anything after "//" so lines like "5 5 // table size" work
    private String stripComment(String line) {
        int commentIndex = line.indexOf("//");
        return commentIndex >= 0 ? line.substring(0, commentIndex) : line;
    }

    // expects "rows cols", e.g. "5 6"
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

    // expects "row col direction", e.g. "1 2 N"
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

    // turns a string like "MRMLRMM" into a list of Command enums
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

    /** Returns a defensive copy so callers can't mess with our internal list. */
    public List<Command> getCommands() {
        return List.copyOf(commands);
    }
}
