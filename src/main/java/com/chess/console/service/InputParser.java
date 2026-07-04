package com.chess.console.service;

import com.chess.console.board.Position;
import com.chess.console.enums.PieceType;

public class InputParser {
    public MoveRequest parse(String command) {
        if (command == null) {
            return null;
        }

        String trimmed = command.trim();
        String[] parts = trimmed.split("\\s+");
        if (parts.length < 2 || parts.length > 3) {
            return null;
        }

        Position from = parseSquare(parts[0]);
        Position to = parseSquare(parts[1]);
        if (from == null || to == null) {
            return null;
        }

        PieceType promotionType = null;
        if (parts.length == 3) {
            promotionType = parsePromotion(parts[2]);
        }
        return new MoveRequest(from, to, promotionType);
    }

    private Position parseSquare(String token) {
        if (token == null || token.length() != 2) {
            return null;
        }

        int col = Character.toLowerCase(token.charAt(0)) - 'a';
        int row = 8 - Character.getNumericValue(token.charAt(1));
        if (col < 0 || col > 7 || row < 0 || row > 7) {
            return null;
        }
        return new Position(row, col);
    }

    private PieceType parsePromotion(String token) {
        return switch (token.toLowerCase()) {
            case "q" -> PieceType.QUEEN;
            case "r" -> PieceType.ROOK;
            case "b" -> PieceType.BISHOP;
            case "n" -> PieceType.KNIGHT;
            default -> null;
        };
    }
}
