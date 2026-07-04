package com.chess.console.strategy;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;
import com.chess.console.piece.Piece;

public class PawnMovement implements MovementStrategy {
    @Override
    public boolean canMove(Board board, Color color, Position from, Position to) {
        int rowDifference = to.row() - from.row();
        int colDifference = Math.abs(to.col() - from.col());
        int direction = color == Color.WHITE ? -1 : 1;

        if (colDifference == 0) {
            if (rowDifference == direction) {
                return board.getPiece(to) == null;
            }
            if (rowDifference == direction * 2 && from.row() == (color == Color.WHITE ? 6 : 1)) {
                Position middle = new Position(from.row() + direction, from.col());
                return board.getPiece(middle) == null && board.getPiece(to) == null;
            }
        }

        if (colDifference == 1 && rowDifference == direction) {
            Piece target = board.getPiece(to);
            return target != null && target.getColor() != color;
        }

        return false;
    }
}
