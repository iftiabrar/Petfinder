#!/bin/sh
# Compiles (if needed) and starts PetFinder on Linux/macOS.
#
# The ":ojdbc8.jar:h2.jar" part of the classpath is what makes the database
# work. Running "java Start" on its own fails with "No suitable driver found".
cd "$(dirname "$0")" || exit 1

if [ ! -f h2.jar ] && [ ! -f ojdbc8.jar ]; then
    echo "No database driver found in this folder."
    echo "Run ./setup.sh first - it downloads the small H2 driver, which lets"
    echo "PetFinder run without installing a database."
    exit 1
fi

if ! command -v javac >/dev/null 2>&1; then
    echo "javac was not found. You need a JDK (not just a JRE) on your PATH."
    echo "Install one from https://adoptium.net and try again."
    exit 1
fi

if [ ! -f Start.class ]; then
    echo "Not compiled yet - compiling..."
    javac -encoding UTF-8 -cp ".:ojdbc8.jar:h2.jar" Start.java Class/*.java Frame/*.java || exit 1
fi

java -cp ".:ojdbc8.jar:h2.jar" Start
