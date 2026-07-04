package com.chess.console.state;

import com.chess.console.enums.GameStatus;

public class CheckmateState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.CHECKMATE;
    }

    @Override
    public void handle() {
        System.out.println("Checkmate! Game over.");
    }
}
