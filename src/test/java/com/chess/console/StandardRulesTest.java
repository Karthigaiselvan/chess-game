package com.chess.console;

import com.chess.console.board.Position;
import com.chess.console.enums.Color;
import com.chess.console.enums.PieceType;
import com.chess.console.game.GameEngine;
import com.chess.console.piece.Pawn;
import com.chess.console.piece.Rook;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StandardRulesTest {

    @Test
    void pawnPromotionIsAcceptedWhenSpecified() {
        GameEngine engine = new GameEngine();
        engine.getBoard().clear();
        engine.getBoard().placePiece(new Pawn(Color.WHITE), new Position(1, 0));
        engine.getBoard().placePiece(new Rook(Color.BLACK), new Position(0, 0));

        String result = engine.processMove(new Position(1, 0), new Position(0, 0), PieceType.QUEEN);
        assertEquals("Move accepted.", result);
    }
}
