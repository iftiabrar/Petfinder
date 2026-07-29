#!/bin/sh
# Downloads the H2 database driver so PetFinder can run without installing
# anything. Run this once after cloning. About 2.5 MB.
cd "$(dirname "$0")" || exit 1

if [ -f h2.jar ]; then
    echo "h2.jar is already here - nothing to do."
    echo "Run ./run.sh to start PetFinder."
    exit 0
fi

H2URL="https://repo1.maven.org/maven2/com/h2database/h2/2.2.224/h2-2.2.224.jar"

echo "Downloading the H2 database driver..."
if command -v curl >/dev/null 2>&1; then
    curl -L -o h2.jar "$H2URL"
elif command -v wget >/dev/null 2>&1; then
    wget -O h2.jar "$H2URL"
fi

if [ ! -f h2.jar ]; then
    echo
    echo "  Could not download h2.jar automatically."
    echo "  Download it yourself from:"
    echo "    $H2URL"
    echo "  and save it in this folder as h2.jar"
    exit 1
fi

echo
echo "Done. Now run ./run.sh to start PetFinder."
