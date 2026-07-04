package com.chess.console.board;

import com.chess.console.piece.Piece;

import java.util.Arrays;

public class Board {
    private final Piece[][] squares = new Piece[8][8];

    public void clear() {
        for (Piece[] row : squares) {
            Arrays.fill(row, null);
        }
    }

    public void placePiece(Piece piece, Position position) {
        if (position.isInsideBoard()) {
            squares[position.row()][position.col()] = piece;
        }
    }

    public Piece getPiece(Position position) {
        if (!position.isInsideBoard()) {
            return null;
        }
        return squares[position.row()][position.col()];
    }

    public void removePiece(Position position) {
        if (position.isInsideBoard()) {
            squares[position.row()][position.col()] = null;
        }
    }

    public void movePiece(Position from, Position to) {
        Piece piece = getPiece(from);
        if (piece != null) {
            removePiece(from);
            placePiece(piece, to);
        }
    }

    public Board copy() {
        Board copy = new Board();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = getPiece(new Position(row, col));
                if (piece != null) {
                    copy.placePiece(piece, new Position(row, col));
                }
            }
        }
        return copy;
    }
}
