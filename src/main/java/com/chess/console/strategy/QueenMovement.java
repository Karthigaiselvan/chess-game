package com.chess.console.strategy;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public class QueenMovement implements MovementStrategy {
    @Override
    public boolean canMove(Board board, Color color, Position from, Position to) {
        return new RookMovement().canMove(board, color, from, to) || new BishopMovement().canMove(board, color, from, to);
    }
}
