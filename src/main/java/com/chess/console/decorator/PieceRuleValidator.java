package com.chess.console.decorator;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;
import com.chess.console.piece.Piece;
import com.chess.console.strategy.*;

public class PieceRuleValidator extends MoveValidator {
    @Override
    public String validate(Board board, Color playerColor, Position from, Position to) {
        Piece sourcePiece = board.getPiece(from);
        if (sourcePiece == null) {
            return "No piece at the source square.";
        }

        Piece targetPiece = board.getPiece(to);
        if (targetPiece != null && targetPiece.getColor() == playerColor) {
            return "Cannot capture your own piece.";
        }

        MovementStrategy strategy = switch (sourcePiece.getType()) {
            case PAWN -> new PawnMovement();
            case ROOK -> new RookMovement();
            case BISHOP -> new BishopMovement();
            case KNIGHT -> new KnightMovement();
            case QUEEN -> new QueenMovement();
            case KING -> new KingMovement();
        };

        if (!strategy.canMove(board, playerColor, from, to)) {
            return "Invalid move for " + sourcePiece.getType().name().toLowerCase() + ".";
        }

        return checkNext(board, playerColor, from, to);
    }
}
