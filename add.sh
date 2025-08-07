#!/bin/bash

# Deprecated Addition Module Calculator
# Usage: ./add.sh 10 5

if [ $# -eq 2 ]; then
    # Quick addition for two numbers
    echo "🧮 Using DEPRECATED Addition Module"
    ./gradlew :addition-module:add -Pa="$1" -Pb="$2" -q
elif [ $# -gt 2 ]; then
    # Multiple number addition using the runAddition task
    echo "🧮 Using DEPRECATED Addition Module (Multiple Numbers)"
    export JAVA_HOME=${JAVA_HOME:-/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home}
    ARGS=$(IFS=' '; echo "$*")
    ./gradlew :addition-module:runAddition -Pargs="$ARGS" -q
else
    echo "🧮 DEPRECATED ADDITION MODULE"
    echo "============================="
    echo "Usage: $0 <number1> <number2> [number3] ..."
    echo "Examples:"
    echo "  $0 10 5"
    echo "  $0 10.5 5.3"
    echo "  $0 1 2 3 4 5"
    echo "============================="
    exit 1
fi