package com.chess.console.game;

import com.chess.console.enums.Color;

public class TurnManager {
    private Color currentPlayer = Color.WHITE;

    public Color getCurrentPlayer() {
        return currentPlayer;
    }

    public void switchTurn() {
        currentPlayer = currentPlayer.opposite();
    }
}
