@echo off
echo Compiling...
javac -cp src src/game/Main.java src/world/*.java src/game/*.java src/characters/heros/*.java src/characters/monsters/*.java src/battle/*.java src/battle/actions/*.java src/utils/*.java src/items/*.java src/characters/heros/heroclass/*.java src/market/*.java src/inventory/*.java src/equipment/*.java

if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)

echo Starting Game...
java -cp src game.Main
pause
