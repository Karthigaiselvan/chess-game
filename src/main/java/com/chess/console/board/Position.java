package com.chess.console.board;

public record Position(int row, int col) {
    public boolean isInsideBoard() {
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }
}
