package com.robotsimulator.simulator;

import com.robotsimulator.model.Command;
import com.robotsimulator.model.Direction;
import com.robotsimulator.model.Position;
import com.robotsimulator.model.Table;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Simulator Integration Tests")
class SimulatorTest {

    @Test
    @DisplayName("Example 1: Table 5x5, start (1,2,S), commands MRMLM")
    void example1() {
        Table table = new Table(5, 5);
        Simulator sim = new Simulator(table, new Position(1, 2), Direction.SOUTH);

        // MRMLM:
        // M: (1,2,S) -> (2,2,S)
        // R: (2,2,S) -> (2,2,W)
        // M: (2,2,W) -> (2,1,W)
        // L: (2,1,W) -> (2,1,S)
        // M: (2,1,S) -> (3,1,S)
        List<Command> commands = List.of(
                Command.MOVE, Command.ROTATE_RIGHT, Command.MOVE,
                Command.ROTATE_LEFT, Command.MOVE
        );

        String result = sim.execute(commands);
        assertEquals("3 1 S", result);
    }

    @Test
    @DisplayName("Example 2: Table 5x4, start (1,2,N), commands LMLMMRMMLRM")
    void example2() {
        Table table = new Table(5, 4);
        Simulator sim = new Simulator(table, new Position(1, 2), Direction.NORTH);

        // LMLMMRMMLRM:
        // L: (1,2,N) -> (1,2,W)
        // M: (1,2,W) -> (1,1,W)
        // L: (1,1,W) -> (1,1,S)
        // M: (1,1,S) -> (2,1,S)
        // M: (2,1,S) -> (3,1,S)
        // R: (3,1,S) -> (3,1,W)
        // M: (3,1,W) -> (3,0,W)
        // M: (3,0,W) -> stays (3,0,W) - boundary!
        // L: (3,0,W) -> (3,0,S)
        // R: (3,0,S) -> (3,0,W)
        // M: (3,0,W) -> stays (3,0,W) - boundary!
        List<Command> commands = List.of(
                Command.ROTATE_LEFT, Command.MOVE, Command.ROTATE_LEFT,
                Command.MOVE, Command.MOVE,
                Command.ROTATE_RIGHT, Command.MOVE, Command.MOVE,
                Command.ROTATE_LEFT, Command.ROTATE_RIGHT, Command.MOVE
        );

        String result = sim.execute(commands);
        assertEquals("3 0 W", result);
    }

    @Test
    @DisplayName("Empty command list returns initial state")
    void emptyCommands() {
        Table table = new Table(5, 5);
        Simulator sim = new Simulator(table, new Position(0, 0), Direction.NORTH);

        String result = sim.execute(List.of());
        assertEquals("0 0 N", result);
    }

    @Test
    @DisplayName("Robot stays in place when surrounded by boundaries")
    void robotAt1x1Table() {
        Table table = new Table(1, 1);
        Simulator sim = new Simulator(table, new Position(0, 0), Direction.NORTH);

        String result = sim.execute(List.of(Command.MOVE, Command.MOVE, Command.MOVE));
        assertEquals("0 0 N", result);
    }

    @Test
    @DisplayName("Robot traverses all four directions")
    void squareTraversal() {
        Table table = new Table(5, 5);
        // Start at (2,2) facing North, make a square: M, R, M, R, M, R, M, R
        Simulator sim = new Simulator(table, new Position(2, 2), Direction.NORTH);

        List<Command> commands = List.of(
                Command.MOVE, Command.ROTATE_RIGHT,     // (1,2) -> E
                Command.MOVE, Command.ROTATE_RIGHT,     // (1,3) -> S
                Command.MOVE, Command.ROTATE_RIGHT,     // (2,3) -> W
                Command.MOVE, Command.ROTATE_RIGHT      // (2,2) -> N
        );

        String result = sim.execute(commands);
        assertEquals("2 2 N", result); // back to start
    }

    @Test
    @DisplayName("Multiple boundary collisions are handled gracefully")
    void multipleBoundaryCollisions() {
        Table table = new Table(3, 3);
        // Start at (0,0) facing North, try to move off table multiple times
        Simulator sim = new Simulator(table, new Position(0, 0), Direction.NORTH);

        List<Command> commands = List.of(
                Command.MOVE,           // blocked (north wall)
                Command.ROTATE_LEFT,    // now facing West
                Command.MOVE,           // blocked (west wall)
                Command.ROTATE_LEFT,    // now facing South
                Command.MOVE,           // (1,0,S)
                Command.MOVE            // (2,0,S)
        );

        String result = sim.execute(commands);
        assertEquals("2 0 S", result);
    }
}
