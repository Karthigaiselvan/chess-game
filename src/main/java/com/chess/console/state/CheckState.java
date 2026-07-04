package com.chess.console.state;

import com.chess.console.enums.GameStatus;

public class CheckState implements GameState {
    @Override
    public GameStatus getStatus() {
        return GameStatus.CHECK;
    }

    @Override
    public void handle() {
        System.out.println("Check! Protect your king.");
    }
}
