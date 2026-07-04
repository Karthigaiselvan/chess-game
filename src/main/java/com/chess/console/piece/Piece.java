package com.chess.console.piece;

import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;

public abstract class Piece {
    protected final Color color;
    protected final PieceType type;

    protected Piece(Color color, PieceType type) {
        this.color = color;
        this.type = type;
    }

    public Color getColor() {
        return color;
    }

    public PieceType getType() {
        return type;
    }

    public abstract String symbol();
}
