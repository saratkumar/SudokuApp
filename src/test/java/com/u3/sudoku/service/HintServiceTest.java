package com.u3.sudoku.service;

import com.u3.sudoku.model.SudokuBoard;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HintServiceTest {

    private final HintService service =
            new HintService();

    @Test
    void shouldRevealHint() {

        SudokuBoard board =
                new PuzzleGenerator(
                        new SudokuSolverService())
                        .generatePuzzle();

        String result =
                service.revealHint(board);

        assertTrue(
                result.startsWith("Hint"));
    }

    @Test
    void shouldUpdateBoard() {

        SudokuBoard board =
                new PuzzleGenerator(
                        new SudokuSolverService())
                        .generatePuzzle();

        int before = countFilled(board);

        service.revealHint(board);

        int after = countFilled(board);

        assertTrue(after > before);
    }

    private int countFilled(
            SudokuBoard board) {

        int count = 0;

        for (int[] row :
                board.getCurrentGrid()) {

            for (int value : row) {

                if (value != 0) {
                    count++;
                }
            }
        }

        return count;
    }
}