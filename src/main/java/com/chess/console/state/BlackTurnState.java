package com.chess.console.state;

import com.chess.console.enums.GameStatus;

public class BlackTurnState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.RUNNING;
    }

    @Override
    public void handle() {
        System.out.println("Black to move");
    }
}
