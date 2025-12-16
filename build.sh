#!/bin/bash

# Library System Build Script

cd "$(dirname "$0")" || exit 1

# Create lib and bin directories
mkdir -p lib bin

# Check if JavaFX JARs already exist
if [ ! -f "lib/javafx-base-21.0.2-linux.jar" ]; then
    echo "📦 Downloading JavaFX 21 JARs from Maven Central..."
    cd lib
    
    wget -q https://repo1.maven.org/maven2/org/openjfx/javafx-base/21.0.2/javafx-base-21.0.2-linux.jar && echo "✓ javafx-base downloaded"
    wget -q https://repo1.maven.org/maven2/org/openjfx/javafx-controls/21.0.2/javafx-controls-21.0.2-linux.jar && echo "✓ javafx-controls downloaded"
    wget -q https://repo1.maven.org/maven2/org/openjfx/javafx-graphics/21.0.2/javafx-graphics-21.0.2-linux.jar && echo "✓ javafx-graphics downloaded"
    wget -q https://repo1.maven.org/maven2/org/openjfx/javafx-fxml/21.0.2/javafx-fxml-21.0.2-linux.jar && echo "✓ javafx-fxml downloaded"
    
    if [ $? -ne 0 ]; then
        echo "❌ Failed to download JavaFX. Make sure you have internet connection."
        exit 1
    fi
    
    cd ..
else
    echo "✓ JavaFX JARs already present"
fi

# Compile Java files
echo "🔨 Compiling Java files..."
javac -cp "lib/*" -d bin src/*.java 2>&1

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "📋 To run the application, execute: ./run.sh"
else
    echo "❌ Compilation failed!"
    exit 1
fi
