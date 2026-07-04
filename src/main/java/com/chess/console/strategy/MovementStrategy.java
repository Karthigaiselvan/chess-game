package com.chess.console.strategy;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;

public interface MovementStrategy {
    boolean canMove(Board board, Color color, Position from, Position to);
}
