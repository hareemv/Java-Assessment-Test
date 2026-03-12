package com.robotsimulator.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Direction Tests")
class DirectionTest {

    @Test
    @DisplayName("Rotate right from each direction follows clockwise order")
    void rotateRight() {
        assertEquals(Direction.EAST, Direction.NORTH.rotateRight());
        assertEquals(Direction.SOUTH, Direction.EAST.rotateRight());
        assertEquals(Direction.WEST, Direction.SOUTH.rotateRight());
        assertEquals(Direction.NORTH, Direction.WEST.rotateRight());
    }

    @Test
    @DisplayName("Rotate left from each direction follows counter-clockwise order")
    void rotateLeft() {
        assertEquals(Direction.WEST, Direction.NORTH.rotateLeft());
        assertEquals(Direction.NORTH, Direction.EAST.rotateLeft());
        assertEquals(Direction.EAST, Direction.SOUTH.rotateLeft());
        assertEquals(Direction.SOUTH, Direction.WEST.rotateLeft());
    }

    @Test
    @DisplayName("Full rotation right returns to original direction")
    void fullRotationRight() {
        Direction direction = Direction.NORTH;
        for (int i = 0; i < 4; i++) {
            direction = direction.rotateRight();
        }
        assertEquals(Direction.NORTH, direction);
    }

    @Test
    @DisplayName("Full rotation left returns to original direction")
    void fullRotationLeft() {
        Direction direction = Direction.NORTH;
        for (int i = 0; i < 4; i++) {
            direction = direction.rotateLeft();
        }
        assertEquals(Direction.NORTH, direction);
    }

    @ParameterizedTest
    @CsvSource({"N, NORTH", "E, EAST", "S, SOUTH", "W, WEST"})
    @DisplayName("Parse direction from abbreviation")
    void fromAbbreviation(String abbreviation, Direction expected) {
        assertEquals(expected, Direction.fromAbbreviation(abbreviation));
    }

    @Test
    @DisplayName("Parse invalid abbreviation throws exception")
    void fromInvalidAbbreviation() {
        assertThrows(IllegalArgumentException.class, () -> Direction.fromAbbreviation("X"));
    }

    @Test
    @DisplayName("Direction deltas are correct for coordinate system")
    void directionDeltas() {
        // North: move up (row decreases)
        assertEquals(-1, Direction.NORTH.getRowDelta());
        assertEquals(0, Direction.NORTH.getColDelta());

        // South: move down (row increases)
        assertEquals(1, Direction.SOUTH.getRowDelta());
        assertEquals(0, Direction.SOUTH.getColDelta());

        // East: move right (col increases)
        assertEquals(0, Direction.EAST.getRowDelta());
        assertEquals(1, Direction.EAST.getColDelta());

        // West: move left (col decreases)
        assertEquals(0, Direction.WEST.getRowDelta());
        assertEquals(-1, Direction.WEST.getColDelta());
    }

    @Test
    @DisplayName("toString returns abbreviation")
    void toStringReturnsAbbreviation() {
        assertEquals("N", Direction.NORTH.toString());
        assertEquals("E", Direction.EAST.toString());
        assertEquals("S", Direction.SOUTH.toString());
        assertEquals("W", Direction.WEST.toString());
    }
}
