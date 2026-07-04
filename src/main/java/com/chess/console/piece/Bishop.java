package com.chess.console.piece;

import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;

public class Bishop extends Piece {
    public Bishop(Color color) {
        super(color, PieceType.BISHOP);
    }

    @Override
    public String symbol() {
        return color == Color.WHITE ? "b" : "B";
    }
}
