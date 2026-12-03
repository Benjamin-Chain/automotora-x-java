#!/usr/bin/env sh
# Compila y abre Automotora X (requiere Java 11 o superior).
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir -p out
javac -encoding UTF-8 -cp "lib/*" -d out $(find src -name "*.java")
cp -r src/images out/images
java -cp "out:lib/*" Vista.PantallaCarga
