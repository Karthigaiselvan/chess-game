package com.chess.console.piece;

import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;

public class Rook extends Piece {
    public Rook(Color color) {
        super(color, PieceType.ROOK);
    }

    @Override
    public String symbol() {
        return color == Color.WHITE ? "r" : "R";
    }
}
