package com.chess.console.strategy;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public class KnightMovement implements MovementStrategy {
    @Override
    public boolean canMove(Board board, Color color, Position from, Position to) {
        int rowDifference = Math.abs(to.row() - from.row());
        int colDifference = Math.abs(to.col() - from.col());
        return (rowDifference == 2 && colDifference == 1) || (rowDifference == 1 && colDifference == 2);
    }
}
