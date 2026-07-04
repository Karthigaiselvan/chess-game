package com.chess.console.service;

import com.chess.console.board.Position;
import com.chess.console.enums.PieceType;

public record MoveRequest(Position from, Position to, PieceType promotionType) {
}
