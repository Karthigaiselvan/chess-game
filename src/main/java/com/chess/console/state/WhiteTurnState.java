package com.chess.console.state;

import com.chess.console.enums.GameStatus;

public class WhiteTurnState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.RUNNING;
    }

    @Override
    public void handle() {
        System.out.println("White to move");
    }
}
