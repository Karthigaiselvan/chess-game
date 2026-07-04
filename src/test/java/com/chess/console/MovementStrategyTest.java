package com.chess.console;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.enums.Color;
import com.chess.console.piece.Knight;
import com.chess.console.piece.Pawn;
import com.chess.console.strategy.KnightMovement;
import com.chess.console.strategy.PawnMovement;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MovementStrategyTest {

    @Test
    void pawnCanMoveForwardOneWhenSquareEmpty() {
        Board board = new Board();
        board.clear();
        board.placePiece(new Pawn(Color.WHITE), new Position(6, 3));

        PawnMovement movement = new PawnMovement();
        assertTrue(movement.canMove(board, Color.WHITE, new Position(6, 3), new Position(5, 3)));
    }

    @Test
    void pawnCannotMoveDiagonallyWithoutCapturing() {
        Board board = new Board();
        board.clear();
        board.placePiece(new Pawn(Color.WHITE), new Position(6, 3));

        PawnMovement movement = new PawnMovement();
        assertFalse(movement.canMove(board, Color.WHITE, new Position(6, 3), new Position(5, 4)));
    }

    @Test
    void knightMovesInLShape() {
        Board board = new Board();
        board.clear();
        board.placePiece(new Knight(Color.WHITE), new Position(4, 4));

        KnightMovement movement = new KnightMovement();
        assertTrue(movement.canMove(board, Color.WHITE, new Position(4, 4), new Position(2, 3)));
    }
}
