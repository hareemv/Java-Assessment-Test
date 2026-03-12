# Robot Simulator

A Java program for simulating and testing the movement of robots on a table grid.

## Overview

The Robot Simulator reads an input describing a table size, a robot's initial position and orientation, and a sequence of movement commands. It then simulates the robot's movement and outputs the final position and orientation.

## Prerequisites

- **Java 17** or later ([Download](https://adoptium.net/))
- **Apache Maven 3.8+** ([Download](https://maven.apache.org/download.cgi))

Verify installation:
```bash
java -version
mvn -version
```

## Building the Project

From the project root directory:

```bash
mvn clean package
```

This compiles the code, runs all tests, and produces `target/robot-simulator-1.0.0.jar`.

## Running the Program

### Option 1: Using the JAR with an input file

```bash
java -jar target/robot-simulator-1.0.0.jar examples/example1.txt
```

### Option 2: Using the run script (Windows)

```cmd
run.bat examples\example1.txt
```

### Option 3: Using the run script (Linux/Mac)

```bash
chmod +x run.sh
./run.sh examples/example1.txt
```

### Option 4: Run the built-in demo (no arguments)

```bash
java -jar target/robot-simulator-1.0.0.jar
```

This runs both example test sequences and displays the results.

## Input Format

The input is a text file with 3 lines:

```
<rows> <cols>           // Table dimensions
<row> <col> <direction> // Robot start position and facing direction
<commands>              // Sequence of movement commands
```

- **Table size**: Two positive integers (rows and columns). Upper-left corner is `(0, 0)`.
- **Position**: Row index, column index, and direction (`N`, `E`, `S`, `W`).
- **Commands**: A string of single-letter commands:
  - `M` — Move forward one tile in the current direction
  - `R` — Rotate 90° clockwise (right)
  - `L` — Rotate 90° counter-clockwise (left)

Lines may contain trailing comments starting with `//`.

## Coordinate System

```
        Col 0   Col 1   Col 2   Col 3
Row 0  (0,0)   (0,1)   (0,2)   (0,3)
Row 1  (1,0)   (1,1)   (1,2)   (1,3)
Row 2  (2,0)   (2,1)   (2,2)   (2,3)
Row 3  (3,0)   (3,1)   (3,2)   (3,3)
```

- **North (N)**: Decreasing row (moving up)
- **South (S)**: Increasing row (moving down)
- **East (E)**: Increasing column (moving right)
- **West (W)**: Decreasing column (moving left)

If the robot would move off the edge of the table, it stays in its current position.

## Test Sequences and Expected Outputs

### Example 1

**Input** (`examples/example1.txt`):
```
5 5
1 2 S
MRMLM
```

**Step-by-step execution:**
| Step | Command | Position | Direction | Notes |
|------|---------|----------|-----------|-------|
| Init |         | (1, 2)   | S         |       |
| 1    | M       | (2, 2)   | S         | Move south |
| 2    | R       | (2, 2)   | W         | Rotate right: S → W |
| 3    | M       | (2, 1)   | W         | Move west |
| 4    | L       | (2, 1)   | S         | Rotate left: W → S |
| 5    | M       | (3, 1)   | S         | Move south |

**Output:** `3 1 S`

### Example 2

**Input** (`examples/example2.txt`):
```
5 4
1 2 N
LMLMMRMMLRM
```

**Step-by-step execution:**
| Step | Command | Position | Direction | Notes |
|------|---------|----------|-----------|-------|
| Init |         | (1, 2)   | N         |       |
| 1    | L       | (1, 2)   | W         | Rotate left: N → W |
| 2    | M       | (1, 1)   | W         | Move west |
| 3    | L       | (1, 1)   | S         | Rotate left: W → S |
| 4    | M       | (2, 1)   | S         | Move south |
| 5    | M       | (3, 1)   | S         | Move south |
| 6    | R       | (3, 1)   | W         | Rotate right: S → W |
| 7    | M       | (3, 0)   | W         | Move west |
| 8    | M       | (3, 0)   | W         | Blocked by west wall |
| 9    | L       | (3, 0)   | S         | Rotate left: W → S |
| 10   | R       | (3, 0)   | W         | Rotate right: S → W |
| 11   | M       | (3, 0)   | W         | Blocked by west wall |

**Output:** `3 0 W`

## Running Tests

```bash
mvn test
```

## Project Structure

```
robot-simulator/
├── pom.xml                           # Maven build configuration
├── README.md                         # This file
├── run.bat                           # Windows run script
├── run.sh                            # Linux/Mac run script
├── examples/
│   ├── example1.txt                  # Example input 1
│   └── example2.txt                  # Example input 2
└── src/
    ├── main/java/com/robotsimulator/
    │   ├── RobotSimulatorApp.java    # Main entry point
    │   ├── model/
    │   │   ├── Command.java          # Command enum (M, R, L)
    │   │   ├── Direction.java        # Direction enum (N, E, S, W)
    │   │   ├── Position.java         # Immutable position (row, col)
    │   │   ├── Robot.java            # Robot with state and behavior
    │   │   └── Table.java            # Table grid with bounds checking
    │   ├── parser/
    │   │   └── InputParser.java      # Input text/file parser
    │   └── simulator/
    │       └── Simulator.java        # Simulation orchestrator
    └── test/java/com/robotsimulator/
        ├── model/
        │   ├── DirectionTest.java    # Direction rotation tests
        │   ├── RobotTest.java        # Robot movement & boundary tests
        │   └── TableTest.java        # Table bounds tests
        ├── parser/
        │   └── InputParserTest.java  # Parser tests
        └── simulator/
            └── SimulatorTest.java    # End-to-end simulation tests
```

## Design Decisions

- **Immutable Position**: `Position` is an immutable value object — moving returns a new instance, preventing accidental state mutation.
- **Direction with Deltas**: Each `Direction` enum value encodes its movement delta, keeping movement logic close to the direction definition.
- **Boundary Safety**: The robot silently ignores moves that would take it off the table, rather than throwing an error.
- **Separation of Concerns**: Input parsing, domain model, and simulation logic are in separate packages for maintainability.
- **Extensibility**: New commands can be added by extending the `Command` enum and adding handling in `Robot.execute()`.
