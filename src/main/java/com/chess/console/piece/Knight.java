package com.chess.console.piece;

import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;

public class Knight extends Piece {
    public Knight(Color color) {
        super(color, PieceType.KNIGHT);
    }

    @Override
    public String symbol() {
        return color == Color.WHITE ? "n" : "N";
    }
}
