#!/bin/bash
# Robot Simulator - Linux/Mac Run Script
# Usage: ./run.sh <input-file>
# Example: ./run.sh examples/example1.txt

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$SCRIPT_DIR"

if [ ! -f "target/robot-simulator-1.0.0.jar" ]; then
    echo "Building project..."
    mvn clean package -q
    if [ $? -ne 0 ]; then
        echo "Build failed. Please ensure Maven and Java 17+ are installed."
        exit 1
    fi
fi

if [ -z "$1" ]; then
    java -jar target/robot-simulator-1.0.0.jar
else
    java -jar target/robot-simulator-1.0.0.jar "$1"
fi
