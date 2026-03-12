package com.robotsimulator;

import com.robotsimulator.model.Command;
import com.robotsimulator.parser.InputParser;
import com.robotsimulator.simulator.Simulator;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Main entry point for the Robot Simulator application.
 * <p>
 * Usage:
 * <pre>
 *   java -jar robot-simulator.jar input.txt          # Read from file
 *   java -jar robot-simulator.jar "5 5\n1 2 N\nMRM"  # Read from inline text (with newlines)
 * </pre>
 * If no arguments are provided, a built-in demo is executed.
 */
public class RobotSimulatorApp {

    public static void main(String[] args) {
        if (args.length == 0) {
            runDemo();
            return;
        }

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
     * Runs the simulation from a file path or inline text.
     *
     * @param input either a file path or inline text.
     * @return the final robot state.
     * @throws IOException if a file cannot be read.
     */
    public static String runFromInput(String input) throws IOException {
        InputParser parser = new InputParser();

        // Check if the input is a file path
        Path path = Path.of(input);
        if (path.toFile().exists()) {
            parser.parseFile(path);
        } else {
            // Treat as inline text (replace literal \n with actual newlines)
            String text = input.replace("\\n", "\n");
            parser.parseText(text);
        }

        Simulator simulator = new Simulator(
                parser.getTable(),
                parser.getInitialPosition(),
                parser.getInitialDirection()
        );

        List<Command> commands = parser.getCommands();
        return simulator.execute(commands);
    }

    /**
     * Runs the built-in demo examples when no arguments are provided.
     */
    private static void runDemo() {
        System.out.println("=== Robot Simulator ===");
        System.out.println();

        // Example 1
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

        // Example 2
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
