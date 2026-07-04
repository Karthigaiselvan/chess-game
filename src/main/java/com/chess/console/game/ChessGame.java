package com.chess.console.game;

import com.chess.console.service.InputParser;
import com.chess.console.service.BoardPrinter;
import com.chess.console.service.MoveRequest;
import com.chess.console.singleton.Logger;

public class ChessGame {
    private final GameEngine gameEngine;
    private final InputParser inputParser;
    private final BoardPrinter boardPrinter;
    private final Logger logger;

    public ChessGame() {
        this.gameEngine = new GameEngine();
        this.inputParser = new InputParser();
        this.boardPrinter = new BoardPrinter();
        this.logger = Logger.getInstance();
    }

    public void start() {
        logger.info("Chess game started.");
        boardPrinter.print(gameEngine.getBoard());
        gameEngine.printTurn();
    }

    public String play(String command) {
        MoveRequest request = inputParser.parse(command);
        if (request == null) {
            return "Please enter a move like e2 e4 or e7 e8 q for promotion";
        }
        String result = gameEngine.processMove(request.from(), request.to(), request.promotionType());
        boardPrinter.print(gameEngine.getBoard());
        gameEngine.printTurn();
        return result;
    }

    public boolean isOver() {
        return gameEngine.getStatus() == com.chess.console.enums.GameStatus.CHECKMATE
                || gameEngine.getStatus() == com.chess.console.enums.GameStatus.STALEMATE;
    }
}
