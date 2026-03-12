package com.robotsimulator.parser;

import com.robotsimulator.model.Command;
import com.robotsimulator.model.Direction;
import com.robotsimulator.model.Position;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("InputParser Tests")
class InputParserTest {

    @Test
    @DisplayName("Parse valid input text")
    void parseValidInput() {
        String input = """
                5 5
                1 2 N
                MRMLRMM
                """;
        InputParser parser = new InputParser().parseText(input);

        assertEquals(5, parser.getTable().getRows());
        assertEquals(5, parser.getTable().getCols());
        assertEquals(new Position(1, 2), parser.getInitialPosition());
        assertEquals(Direction.NORTH, parser.getInitialDirection());
        assertEquals(7, parser.getCommands().size());
    }

    @Test
    @DisplayName("Parse input with inline comments")
    void parseInputWithComments() {
        String input = """
                5 6 // Table size
                1 2 N // Initial position
                MRM // Commands
                """;
        InputParser parser = new InputParser().parseText(input);

        assertEquals(5, parser.getTable().getRows());
        assertEquals(6, parser.getTable().getCols());
        assertEquals(new Position(1, 2), parser.getInitialPosition());
        assertEquals(Direction.NORTH, parser.getInitialDirection());
        assertEquals(List.of(Command.MOVE, Command.ROTATE_RIGHT, Command.MOVE), parser.getCommands());
    }

    @Test
    @DisplayName("Parse input with extra whitespace and blank lines")
    void parseInputWithWhitespace() {
        String input = """
                
                  5  5  
                
                  1  2  S  
                
                  MRMLM  
                """;
        InputParser parser = new InputParser().parseText(input);

        assertEquals(5, parser.getTable().getRows());
        assertEquals(5, parser.getTable().getCols());
        assertEquals(new Position(1, 2), parser.getInitialPosition());
        assertEquals(Direction.SOUTH, parser.getInitialDirection());
    }

    @Test
    @DisplayName("Fewer than 3 meaningful lines throws exception")
    void insufficientLines() {
        String input = "5 5\n1 2 N";
        assertThrows(IllegalArgumentException.class, () -> new InputParser().parseText(input));
    }

    @Test
    @DisplayName("Invalid table size throws exception")
    void invalidTableSize() {
        String input = """
                ABC
                1 2 N
                MRM
                """;
        assertThrows(IllegalArgumentException.class, () -> new InputParser().parseText(input));
    }

    @Test
    @DisplayName("Invalid direction throws exception")
    void invalidDirection() {
        String input = """
                5 5
                1 2 X
                MRM
                """;
        assertThrows(IllegalArgumentException.class, () -> new InputParser().parseText(input));
    }

    @Test
    @DisplayName("Invalid command character throws exception")
    void invalidCommand() {
        String input = """
                5 5
                1 2 N
                MXRM
                """;
        assertThrows(IllegalArgumentException.class, () -> new InputParser().parseText(input));
    }

    @Test
    @DisplayName("Commands list is immutable")
    void commandsListIsImmutable() {
        String input = """
                5 5
                1 2 N
                MRM
                """;
        InputParser parser = new InputParser().parseText(input);
        assertThrows(UnsupportedOperationException.class, () -> parser.getCommands().add(Command.MOVE));
    }
}
