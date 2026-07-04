package com.chess.console.state;

import com.chess.console.enums.GameStatus;

public interface GameState {
    GameStatus getStatus();
    void handle();
}
