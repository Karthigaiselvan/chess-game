package com.chess.console.state;

import com.chess.console.enums.GameStatus;

public class StalemateState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.STALEMATE;
    }

    @Override
    public void handle() {
        System.out.println("Stalemate! The game is a draw.");
    }
}
