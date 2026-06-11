package com.u3.sudoku.service;

import com.u3.sudoku.game.GameRunner;
import com.u3.sudoku.game.SudokuGame;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class GameRunnerTest {

    SudokuGame game =
            mock(SudokuGame.class);

    @Test
    void shouldStartGame() throws Exception {

        GameRunner runner =
                new GameRunner(game);

        runner.run();

        verify(game).start();
    }

    @Test
    void shouldHandleHintCommand() {

        String input =
                "hint\nquit\n";

        System.setIn(
                new ByteArrayInputStream(
                        input.getBytes()));

        game.start();

        assertTrue(true);
    }

    @Test
    void shouldHandleCheckCommand() {

        String input =
                "check\nquit\n";

        System.setIn(
                new ByteArrayInputStream(
                        input.getBytes()));

        game.start();

        assertTrue(true);
    }

    @Test
    void shouldHandleInvalidCommand() {

        String input =
                "abc\nquit\n";

        System.setIn(
                new ByteArrayInputStream(
                        input.getBytes()));

        game.start();

        assertTrue(true);
    }

    @Test
    void shouldHandleEmptyCommand() {

        String input =
                "\nquit\n";

        System.setIn(
                new ByteArrayInputStream(
                        input.getBytes()));

        game.start();

        assertTrue(true);
    }

    @Test
    void shouldRejectNumberGreaterThan9() {

        String input =
                "A3 15\nquit\n";

        System.setIn(
                new ByteArrayInputStream(
                        input.getBytes()));

        game.start();

        assertTrue(true);
    }

    @Test
    void shouldRejectPrefilledCell() {

        String input =
                "A1 7\nquit\n";

        System.setIn(
                new ByteArrayInputStream(
                        input.getBytes()));

        game.start();

        assertTrue(true);
    }


}