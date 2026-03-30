#!/bin/bash
# ─────────────────────────────────────────────────────────────
#  Compile and run the Ride Sharing System
#  Run this script from the RideSharingSystem/ root folder
# ─────────────────────────────────────────────────────────────

echo "======================================"
echo "  Building Ride Sharing System v2.0"
echo "======================================"

# Create output directory
mkdir -p out
mkdir -p logs

# Compile all .java files preserving package structure
javac -d out \
  src/main/java/com/ridesystem/interfaces/*.java \
  src/main/java/com/ridesystem/exceptions/*.java \
  src/main/java/com/ridesystem/model/*.java \
  src/main/java/com/ridesystem/fare/*.java \
  src/main/java/com/ridesystem/util/*.java \
  src/main/java/com/ridesystem/thread/*.java \
  src/main/java/com/ridesystem/service/*.java \
  src/main/java/com/ridesystem/Main.java

if [ $? -eq 0 ]; then
    echo ""
    echo "  Compilation successful!"
    echo "  Starting application..."
    echo ""
    java -cp out com.ridesystem.Main
else
    echo ""
    echo "  Compilation FAILED. Check errors above."
fi
