package com.chess.console.service;

import com.chess.console.board.Board;
import com.chess.console.piece.Piece;

public class BoardPrinter {
    public void print(Board board) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < 8; row++) {
            sb.append(8 - row).append(" ");
            for (int col = 0; col < 8; col++) {
                Piece piece = board.getPiece(new com.chess.console.board.Position(row, col));
                sb.append(piece == null ? "." : piece.symbol()).append(" ");
            }
            sb.append("\n");
        }
        sb.append("  a b c d e f g h\n");
        System.out.println(sb);
    }
}
