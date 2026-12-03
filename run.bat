@echo off
rem Compila y abre Automotora X (requiere Java 11 o superior).
cd /d "%~dp0"
if exist out rmdir /s /q out
mkdir out
dir /s /b src\*.java > sources.txt
javac -encoding UTF-8 -cp "lib/*" -d out @sources.txt
del sources.txt
xcopy /e /i /q src\images out\images > nul
java -cp "out;lib/*" Vista.PantallaCarga
