package com.robotsimulator.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Robot Tests")
class RobotTest {

    @Test
    @DisplayName("Robot initializes with correct position and direction")
    void initialization() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(1, 2), Direction.NORTH, table);

        assertEquals(new Position(1, 2), robot.getPosition());
        assertEquals(Direction.NORTH, robot.getDirection());
    }

    @Test
    @DisplayName("Robot cannot be placed outside table bounds")
    void invalidInitialPosition() {
        Table table = new Table(5, 5);
        assertThrows(IllegalArgumentException.class,
                () -> new Robot(new Position(5, 5), Direction.NORTH, table));
    }

    @Test
    @DisplayName("Move command advances robot in facing direction")
    void moveForward() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 2), Direction.SOUTH, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(3, 2), robot.getPosition());
    }

    @Test
    @DisplayName("Move north decreases row")
    void moveNorth() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 2), Direction.NORTH, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(1, 2), robot.getPosition());
    }

    @Test
    @DisplayName("Move east increases column")
    void moveEast() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 2), Direction.EAST, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(2, 3), robot.getPosition());
    }

    @Test
    @DisplayName("Move west decreases column")
    void moveWest() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 2), Direction.WEST, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(2, 1), robot.getPosition());
    }

    @Test
    @DisplayName("Robot stays in place when moving would go off table - north edge")
    void moveOffTableNorth() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(0, 2), Direction.NORTH, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(0, 2), robot.getPosition());
    }

    @Test
    @DisplayName("Robot stays in place when moving would go off table - south edge")
    void moveOffTableSouth() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(4, 2), Direction.SOUTH, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(4, 2), robot.getPosition());
    }

    @Test
    @DisplayName("Robot stays in place when moving would go off table - west edge")
    void moveOffTableWest() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 0), Direction.WEST, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(2, 0), robot.getPosition());
    }

    @Test
    @DisplayName("Robot stays in place when moving would go off table - east edge")
    void moveOffTableEast() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 4), Direction.EAST, table);
        robot.execute(Command.MOVE);
        assertEquals(new Position(2, 4), robot.getPosition());
    }

    @Test
    @DisplayName("Rotate right changes direction clockwise")
    void rotateRight() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 2), Direction.NORTH, table);
        robot.execute(Command.ROTATE_RIGHT);
        assertEquals(Direction.EAST, robot.getDirection());
        assertEquals(new Position(2, 2), robot.getPosition()); // position unchanged
    }

    @Test
    @DisplayName("Rotate left changes direction counter-clockwise")
    void rotateLeft() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(2, 2), Direction.NORTH, table);
        robot.execute(Command.ROTATE_LEFT);
        assertEquals(Direction.WEST, robot.getDirection());
        assertEquals(new Position(2, 2), robot.getPosition()); // position unchanged
    }

    @Test
    @DisplayName("getState returns formatted state string")
    void getState() {
        Table table = new Table(5, 5);
        Robot robot = new Robot(new Position(3, 2), Direction.EAST, table);
        assertEquals("3 2 E", robot.getState());
    }
}
