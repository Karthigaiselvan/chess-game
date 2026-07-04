package com.chess.console.strategy;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public class BishopMovement implements MovementStrategy {
    @Override
    public boolean canMove(Board board, Color color, Position from, Position to) {
        int rowDifference = Math.abs(to.row() - from.row());
        int colDifference = Math.abs(to.col() - from.col());
        if (rowDifference != colDifference) {
            return false;
        }

        int rowStep = Integer.compare(to.row() - from.row(), 0);
        int colStep = Integer.compare(to.col() - from.col(), 0);

        Position current = new Position(from.row() + rowStep, from.col() + colStep);
        while (!current.equals(to)) {
            if (board.getPiece(current) != null) {
                return false;
            }
            current = new Position(current.row() + rowStep, current.col() + colStep);
        }

        return true;
    }
}
