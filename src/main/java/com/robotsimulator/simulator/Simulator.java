package com.robotsimulator.simulator;

import com.robotsimulator.model.Command;
import com.robotsimulator.model.Direction;
import com.robotsimulator.model.Position;
import com.robotsimulator.model.Robot;
import com.robotsimulator.model.Table;

import java.util.List;

/**
 * Orchestrates the robot simulation.
 * Creates a robot on a table and executes a sequence of commands.
 */
public class Simulator {

    private final Table table;
    private final Robot robot;

    /**
     * Creates a Simulator with the given table and robot configuration.
     *
     * @param table            the table on which the robot moves.
     * @param initialPosition  the starting position of the robot.
     * @param initialDirection the starting direction of the robot.
     */
    public Simulator(Table table, Position initialPosition, Direction initialDirection) {
        this.table = table;
        this.robot = new Robot(initialPosition, initialDirection, table);
    }

    /**
     * Executes a sequence of commands on the robot.
     *
     * @param commands the list of commands to execute.
     * @return the final state of the robot as a string (e.g. "3 2 E").
     */
    public String execute(List<Command> commands) {
        for (Command command : commands) {
            robot.execute(command);
        }
        return robot.getState();
    }

    /**
     * @return the robot being simulated.
     */
    public Robot getRobot() {
        return robot;
    }

    /**
     * @return the table on which the simulation runs.
     */
    public Table getTable() {
        return table;
    }
}
