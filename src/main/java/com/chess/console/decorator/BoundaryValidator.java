package com.chess.console.decorator;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public class BoundaryValidator extends MoveValidator {
    @Override
    public String validate(Board board, Color playerColor, Position from, Position to) {
        if (from.equals(to)) {
            return "You must move to a different square.";
        }
        return checkNext(board, playerColor, from, to);
    }
}
