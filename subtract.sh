#!/bin/bash

# Deprecated Subtraction Module Calculator  
# Usage: ./subtract.sh 15 5

if [ $# -eq 2 ]; then
    # Quick subtraction for two numbers
    echo "🧮 Using DEPRECATED Subtraction Module"
    ./gradlew :subtraction-module:subtract -Pa="$1" -Pb="$2" -q
elif [ $# -gt 2 ]; then
    # Multiple number subtraction using the runSubtraction task
    echo "🧮 Using DEPRECATED Subtraction Module (Multiple Numbers)"
    export JAVA_HOME=${JAVA_HOME:-/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home}
    ARGS=$(IFS=' '; echo "$*")
    ./gradlew :subtraction-module:runSubtraction -Pargs="$ARGS" -q
else
    echo "🧮 DEPRECATED SUBTRACTION MODULE"
    echo "================================"
    echo "Usage: $0 <number1> <number2> [number3] ..."
    echo "Examples:"
    echo "  $0 15 5"
    echo "  $0 100.5 25.3"
    echo "  $0 100 10 5 3  (100 - 10 - 5 - 3)"
    echo "================================"
    exit 1
fi