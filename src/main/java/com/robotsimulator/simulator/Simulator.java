package com.robotsimulator.simulator;

import com.robotsimulator.model.Command;
import com.robotsimulator.model.Direction;
import com.robotsimulator.model.Position;
import com.robotsimulator.model.Robot;
import com.robotsimulator.model.Table;

import java.util.List;

/*
 * Ties everything together: takes a table + starting config + commands,
 * creates a Robot, runs the commands one by one, and gives back the result.
 *
 * Kept separate from Robot so the robot class stays focused on its own
 * movement logic and doesn't need to know about parsing or orchestration.
 */
public class Simulator {

    private final Table table;
    private final Robot robot;

    public Simulator(Table table, Position initialPosition, Direction initialDirection) {
        this.table = table;
        this.robot = new Robot(initialPosition, initialDirection, table);
    }

    /** Runs all the commands and returns the robot's final state, e.g. "3 2 E". */
    public String execute(List<Command> commands) {
        for (Command command : commands) {
            robot.execute(command);
        }
        return robot.getState();
    }

    public Robot getRobot() {
        return robot;
    }

    public Table getTable() {
        return table;
    }
}
