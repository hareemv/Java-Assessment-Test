package com.robotsimulator.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Table Tests")
class TableTest {

    @Test
    @DisplayName("Table creation with valid dimensions")
    void validCreation() {
        Table table = new Table(5, 6);
        assertEquals(5, table.getRows());
        assertEquals(6, table.getCols());
    }

    @Test
    @DisplayName("Table creation with zero or negative dimensions throws exception")
    void invalidCreation() {
        assertThrows(IllegalArgumentException.class, () -> new Table(0, 5));
        assertThrows(IllegalArgumentException.class, () -> new Table(5, 0));
        assertThrows(IllegalArgumentException.class, () -> new Table(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> new Table(5, -3));
    }

    @Test
    @DisplayName("Position at (0,0) is within bounds")
    void topLeftCornerIsValid() {
        Table table = new Table(5, 5);
        assertTrue(table.isWithinBounds(new Position(0, 0)));
    }

    @Test
    @DisplayName("Position at max indices is within bounds")
    void bottomRightCornerIsValid() {
        Table table = new Table(5, 6);
        assertTrue(table.isWithinBounds(new Position(4, 5)));
    }

    @Test
    @DisplayName("Position beyond max row is out of bounds")
    void rowOutOfBounds() {
        Table table = new Table(5, 5);
        assertFalse(table.isWithinBounds(new Position(5, 2)));
    }

    @Test
    @DisplayName("Position beyond max column is out of bounds")
    void colOutOfBounds() {
        Table table = new Table(5, 5);
        assertFalse(table.isWithinBounds(new Position(2, 5)));
    }

    @Test
    @DisplayName("Negative positions are out of bounds")
    void negativePositionOutOfBounds() {
        Table table = new Table(5, 5);
        assertFalse(table.isWithinBounds(new Position(-1, 2)));
        assertFalse(table.isWithinBounds(new Position(2, -1)));
    }
}
