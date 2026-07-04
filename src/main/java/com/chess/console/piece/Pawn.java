package com.chess.console.piece;

import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;

public class Pawn extends Piece {
    public Pawn(Color color) {
        super(color, PieceType.PAWN);
    }

    @Override
    public String symbol() {
        return color == Color.WHITE ? "p" : "P";
    }
}
