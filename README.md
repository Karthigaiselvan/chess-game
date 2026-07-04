# Chess-Game

A console-based two-player chess game written in Java.

## What is included
- A full package-based architecture with game, board, piece, strategy, state, decorator, singleton, and service layers
- Two-player turn-based gameplay
- Standard move validation for pieces
- Invalid-move feedback with clear reasons
- Check, checkmate, stalemate, castling, en passant, and promotion support
- JUnit test coverage for movement and basic rules

## Run the game
1. Install Java 17 or newer.
2. Open the project folder.
3. Run:
   ```bash
   javac -d out $(find src/main/java -name "*.java")
   java -cp out com.chess.console.Main
   ```
   ```powershell 
   javac -d out (Get-ChildItem -Recurse -Filter *.java -Path src/main/java | ForEach-Object { $_.FullName })
   java -cp "out;out-test" org.junit.platform.console.ConsoleLauncher --scan-classpath
   ```

## Example moves
- `e2 e4`
- `e7 e5`
- `g1 f3`
- `e7 e8 q` for promotion

## Run tests
If JUnit is available in your environment, you can run the tests with your preferred build tool or by compiling the test sources with JUnit on the classpath.
