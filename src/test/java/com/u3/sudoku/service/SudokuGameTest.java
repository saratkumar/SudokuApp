package com.u3.sudoku.service;

import com.u3.sudoku.game.SudokuGame;
import com.u3.sudoku.model.SudokuBoard;
import com.u3.sudoku.view.ConsolePrinter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuGameTest {

    private SudokuGame game;

    private PuzzleGenerator generator;

    @BeforeEach
    void setup() {

        generator =
                new PuzzleGenerator(
                        new SudokuSolverService());

        game =
                new SudokuGame(
                        generator,
                        new SudokuValidator(),
                        new HintService(),
                        new CompletionService(),
                        new ConsolePrinter()
                );
    }

    @Test
    void shouldAcceptMove() {

        SudokuBoard board =
                generator.generatePuzzle();

        int row = -1;
        int col = -1;

        outer:
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                if (!board.isFixed(r, c)) {
                    row = r;
                    col = c;
                    break outer;
                }
            }
        }

        board.setValue(row, col, 0);

        game.processMove(
                String.valueOf((char)('A' + row))
                        + (col + 1)
                        + " 4",
                board);

        assertEquals(
                4,
                board.getValue(row, col));
    }
}