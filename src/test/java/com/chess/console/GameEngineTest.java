package com.chess.console;

import com.chess.console.board.Position;
import com.chess.console.game.GameEngine;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GameEngineTest {

    @Test
    void initialBoardShouldBeReady() {
        GameEngine engine = new GameEngine();
        assertNotNull(engine.getBoard());
    }

    @Test
    void validPawnMoveShouldBeAccepted() {
        GameEngine engine = new GameEngine();
        String result = engine.processMove(new Position(6, 0), new Position(4, 0));
        assertEquals("Move accepted.", result);
    }
}
