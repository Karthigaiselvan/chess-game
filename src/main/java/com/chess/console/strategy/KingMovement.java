package com.chess.console.strategy;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public class KingMovement implements MovementStrategy {
    @Override
    public boolean canMove(Board board, Color color, Position from, Position to) {
        int rowDifference = Math.abs(to.row() - from.row());
        int colDifference = Math.abs(to.col() - from.col());
        return rowDifference <= 1 && colDifference <= 1 && !(rowDifference == 0 && colDifference == 0);
    }
}
