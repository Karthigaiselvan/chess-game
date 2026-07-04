package com.chess.console.factory;

import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;
import com.chess.console.piece.*;

public class PieceFactory {
    public Piece createPiece(PieceType type, Color color) {
        return switch (type) {
            case KING -> new King(color);
            case QUEEN -> new Queen(color);
            case ROOK -> new Rook(color);
            case BISHOP -> new Bishop(color);
            case KNIGHT -> new Knight(color);
            case PAWN -> new Pawn(color);
        };
    }
}
