#!/bin/bash
# Build script for Quản Lý Nhà Trọ Project

echo "🔨 Compiling Java Project with UTF-8 Encoding..."

# Ensure build directory exists
mkdir -p build/classes

# Compile all Java files with UTF-8 encoding
javac -encoding UTF-8 \
    -d build/classes \
    -cp "lib/*" \
    src/util/UITheme.java \
    src/util/CurrencyUtil.java \
    src/util/PasswordUtil.java \
    src/DTO/*.java \
    src/DAO/*.java \
    src/BLL/*.java \
    src/GUI/*.java \
    2>&1

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "🚀 Running application..."
    java -cp "build/classes:lib/*" GUI.App
else
    echo "❌ Compilation failed! Please check errors above."
    exit 1
fi
