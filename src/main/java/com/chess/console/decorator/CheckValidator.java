package com.chess.console.decorator;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public class CheckValidator extends MoveValidator {
    @Override
    public String validate(Board board, Color playerColor, Position from, Position to) {
        return checkNext(board, playerColor, from, to);
    }
}
