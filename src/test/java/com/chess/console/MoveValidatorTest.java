package com.chess.console;

import com.chess.console.board.Position;
import com.chess.console.enums.Color;
import com.chess.console.enums.GameStatus;
import com.chess.console.game.GameEngine;
import com.chess.console.piece.Bishop;
import com.chess.console.piece.King;
import com.chess.console.piece.Pawn;
import com.chess.console.piece.Rook;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MoveValidatorTest {

    @Test
    void initialBoardShouldBeReady() {
        GameEngine engine = new GameEngine();
        assertNotNull(engine.getBoard());
    }

    @Test
    void whitePawnCanMoveForwardTwoFromInitialPosition() {
        GameEngine engine = new GameEngine();
        String result = engine.processMove(new Position(6, 0), new Position(4, 0));
        assertEquals("Move accepted.", result);
    }

    @Test
    void rookCanMoveHorizontallyWhenPathClear() {
        GameEngine engine = new GameEngine();
        engine.getBoard().clear();
        engine.getBoard().placePiece(new Rook(Color.WHITE), new Position(7, 0));
        engine.getBoard().placePiece(new King(Color.WHITE), new Position(7, 4));

        String result = engine.processMove(new Position(7, 0), new Position(7, 3));
        assertEquals("Move accepted.", result);
    }

    @Test
    void bishopCannotMoveThroughPieces() {
        GameEngine engine = new GameEngine();
        engine.getBoard().clear();
        engine.getBoard().placePiece(new Bishop(Color.WHITE), new Position(7, 2));
        engine.getBoard().placePiece(new Rook(Color.BLACK), new Position(6, 3));
        engine.getBoard().placePiece(new King(Color.WHITE), new Position(7, 4));

        String result = engine.processMove(new Position(7, 2), new Position(5, 4));
        assertNotEquals("Move accepted.", result);
    }

    @Test
    void invalidMoveReportsReasonWhenNoPieceAtSource() {
        GameEngine engine = new GameEngine();
        String result = engine.processMove(new Position(3, 4), new Position(2, 4));
        assertNotEquals("Move accepted.", result);
    }

    @Test
    void checkStateIsReportedWhenOpponentAttacksKing() {
        GameEngine engine = new GameEngine();
        engine.getBoard().clear();
        engine.getBoard().placePiece(new Pawn(Color.WHITE), new Position(6, 0));
        engine.getBoard().placePiece(new Rook(Color.WHITE), new Position(7, 0));
        engine.getBoard().placePiece(new King(Color.BLACK), new Position(7, 7));

        engine.processMove(new Position(6, 0), new Position(5, 0));
        assertEquals(GameStatus.CHECK, engine.getStatus());
    }
}
