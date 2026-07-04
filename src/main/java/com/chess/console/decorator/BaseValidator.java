package com.chess.console.decorator;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public class BaseValidator extends MoveValidator {
    @Override
    public String validate(Board board, Color playerColor, Position from, Position to) {
        if (!from.isInsideBoard() || !to.isInsideBoard()) {
            return "Move is outside the board.";
        }
        return checkNext(board, playerColor, from, to);
    }
}
