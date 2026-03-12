package com.robotsimulator;

import com.robotsimulator.model.Command;
import com.robotsimulator.parser.InputParser;
import com.robotsimulator.simulator.Simulator;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Main entry point. Pass a file path to run from file, or
 * run with no args to see the built-in demo examples.
 */
public class RobotSimulatorApp {

    public static void main(String[] args) {
        // No args? Show the demo
        if (args.length == 0) {
            runDemo();
            return;
        }

        // First arg can be a file path or raw text
        String input = args[0];
        try {
            String result = runFromInput(input);
            System.out.println(result);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Runs the simulation from either a file path or raw inline text.
     * If the string matches a real file, we read it; otherwise treat it as text.
     */
    public static String runFromInput(String input) throws IOException {
        InputParser parser = new InputParser();

        // Check if it's a file or just inline text
        Path path = Path.of(input);
        if (path.toFile().exists()) {
            parser.parseFile(path);
        } else {
            // Inline text — swap literal \n for real newlines
            String text = input.replace("\\n", "\n");
            parser.parseText(text);
        }

        // Build the simulator and run it
        Simulator simulator = new Simulator(
                parser.getTable(),
                parser.getInitialPosition(),
                parser.getInitialDirection()
        );

        // Run commands and return final state
        List<Command> commands = parser.getCommands();
        return simulator.execute(commands);
    }

    /**
     * Runs the two assessment examples to show the simulator in action.
     */
    private static void runDemo() {
        System.out.println("=== Robot Simulator ===");
        System.out.println();

        // --- Example 1 ---
        // Expected step-by-step:
        // M: (1,2,S) -> (2,2,S)  | Move south
        // R: (2,2,S) -> (2,2,W)  | Rotate right: S -> W
        // M: (2,2,W) -> (2,1,W)  | Move west
        // L: (2,1,W) -> (2,1,S)  | Rotate left: W -> S
        // M: (2,1,S) -> (3,1,S)  | Move south
        // Expected output: 3 1 S
        String example1 = """
                5 5
                1 2 S
                MRMLM
                """;
        System.out.println("--- Example 1 ---");
        System.out.println("Input:");
        System.out.println("  5 5");
        System.out.println("  1 2 S");
        System.out.println("  MRMLM");
        try {
            InputParser parser1 = new InputParser().parseText(example1);
            Simulator sim1 = new Simulator(parser1.getTable(), parser1.getInitialPosition(), parser1.getInitialDirection());
            String result1 = sim1.execute(parser1.getCommands());
            System.out.println("Output: " + result1);
        } catch (Exception e) {
            System.err.println("Error in Example 1: " + e.getMessage());
        }

        System.out.println();

        // --- Example 2 ---
        // Expected step-by-step:
        // L: (1,2,N) -> (1,2,W)  | Rotate left: N -> W
        // M: (1,2,W) -> (1,1,W)  | Move west
        // L: (1,1,W) -> (1,1,S)  | Rotate left: W -> S
        // M: (1,1,S) -> (2,1,S)  | Move south
        // M: (2,1,S) -> (3,1,S)  | Move south
        // R: (3,1,S) -> (3,1,W)  | Rotate right: S -> W
        // M: (3,1,W) -> (3,0,W)  | Move west
        // M: (3,0,W) -> (3,0,W)  | Blocked by west wall
        // L: (3,0,W) -> (3,0,S)  | Rotate left: W -> S
        // R: (3,0,S) -> (3,0,W)  | Rotate right: S -> W
        // M: (3,0,W) -> (3,0,W)  | Blocked by west wall
        // Expected output: 3 0 W
        String example2 = """
                5 4
                1 2 N
                LMLMMRMMLRM
                """;
        System.out.println("--- Example 2 ---");
        System.out.println("Input:");
        System.out.println("  5 4");
        System.out.println("  1 2 N");
        System.out.println("  LMLMMRMMLRM");
        try {
            InputParser parser2 = new InputParser().parseText(example2);
            Simulator sim2 = new Simulator(parser2.getTable(), parser2.getInitialPosition(), parser2.getInitialDirection());
            String result2 = sim2.execute(parser2.getCommands());
            System.out.println("Output: " + result2);
        } catch (Exception e) {
            System.err.println("Error in Example 2: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Usage: java -jar robot-simulator-1.0.0.jar <input-file>");
    }
}
