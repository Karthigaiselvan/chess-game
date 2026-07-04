package com.chess.console.decorator;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;
import com.chess.console.piece.Piece;

public class TurnValidator extends MoveValidator {
    @Override
    public String validate(Board board, Color playerColor, Position from, Position to) {
        Piece sourcePiece = board.getPiece(from);
        if (sourcePiece == null) {
            return "No piece at the source square.";
        }
        if (sourcePiece.getColor() != playerColor) {
            return "That piece does not belong to you.";
        }
        return checkNext(board, playerColor, from, to);
    }
}
