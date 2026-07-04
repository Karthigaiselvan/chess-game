package com.chess.console.decorator;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;
import com.chess.console.piece.Piece;

public abstract class MoveValidator {
    protected MoveValidator next;

    public MoveValidator linkWith(MoveValidator next) {
        this.next = next;
        return next;
    }

    public abstract String validate(Board board, Color playerColor, Position from, Position to);

    protected String checkNext(Board board, Color playerColor, Position from, Position to) {
        if (next == null) {
            return null;
        }
        return next.validate(board, playerColor, from, to);
    }
}
