#!/bin/bash

# Library System Run Script

cd "$(dirname "$0")" || exit 1

# Check if compiled classes exist
if [ ! -d "bin" ] || [ ! -f "bin/Main.class" ]; then
    echo "❌ Compiled classes not found. Please run: ./build.sh"
    exit 1
fi

# Set up modules
JAVAFX_MODS="javafx.controls,javafx.fxml,javafx.graphics,javafx.base"

echo "🚀 Starting Library Management System..."
echo ""

# Run the application with module path
# Using --enable-native-access to suppress native access warnings
java --enable-native-access=javafx.graphics \
     --module-path lib \
     --add-modules $JAVAFX_MODS \
     -cp bin Main

