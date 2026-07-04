# Chess Game Architecture and Run Guide

## 1. Project Architecture

The project follows a layered architecture that separates responsibilities and makes the chess engine easier to extend.

### Main packages
- `com.chess.console.main` / `com.chess.console`
  - Entry point for the console application.
- `game`
  - Contains the main game loop and game state management.
- `board`
  - Defines the chessboard and square positions.
- `piece`
  - Represents chess pieces and their piece types.
- `factory`
  - Creates pieces using the factory pattern.
- `state`
  - Handles game states such as turn, check, checkmate, and stalemate.
- `decorator`
  - Implements a chain of validators for move validation.
- `singleton`
  - Provides a shared logger instance.
- `service`
  - Handles input parsing and board rendering.
- `strategy`
  - Implements movement rules for each piece type.
- `enums`
  - Stores shared enums like color, piece type, and game status.

### Design patterns used
- Factory Pattern
  - Used to create chess pieces.
- Singleton Pattern
  - Used for the logger.
- Decorator Pattern
  - Used to validate moves through layered validators.
- State Pattern
  - Used to manage game states such as turn progression and end states.
- Strategy Pattern
  - Used for movement logic of each piece type.

---

## 2. Gameplay Flow

The application works as a turn-based console game for two players.

### Flow summary
1. The game starts and initializes the board.
2. The board is displayed in the console.
3. The current player enters a move in the format:
   - `e2 e4`
   - `e7 e8 q` for promotion
4. The input is parsed and validated.
5. If the move is valid, the board is updated.
6. The game checks whether the move caused:
   - check
   - checkmate
   - stalemate
7. The next player’s turn begins.
8. The loop continues until the game ends.

### Example move flow
- White enters `e2 e4`
- Black enters `e7 e5`
- The engine validates each move and updates the board accordingly.

---

## 3. Exception and Error Handling

The game handles invalid input and illegal moves gracefully.

### Error handling approach
- Invalid board coordinates return a clear message.
- Moves that do not follow piece movement rules are rejected.
- Capturing your own piece is rejected.
- Moves that leave your king in check are rejected.
- Unsupported promotion input is rejected.

### Typical error messages
- `Please enter a move like e2 e4 or e7 e8 q for promotion`
- `No piece at the source square.`
- `That piece does not belong to you.`
- `Invalid move for pawn.`
- `Cannot capture your own piece.`

This ensures the console application is user-friendly and prevents illegal states.

---

## 4. Run Instructions

### Prerequisites
- Java 17 or newer must be installed.
- A terminal or PowerShell window is required.

### Compile and run the game
From the project root, run:

```powershell
javac -d out (Get-ChildItem -Recurse -Filter *.java -Path src/main/java | ForEach-Object { $_.FullName })
java -cp out com.chess.console.Main
```

### Run the tests
```powershell
javac -cp out -d out-test (Get-ChildItem -Recurse -Filter *.java -Path src/test/java | ForEach-Object { $_.FullName })
java -cp "out;out-test" org.junit.platform.console.ConsoleLauncher --scan-classpath
```

---

## 5. Notes

The current implementation focuses on a high-quality console-based chess game with standard rule support for:
- turns
- movement
- invalid move rejection
- check/checkmate/stalemate
- castling
- en passant
- promotion
