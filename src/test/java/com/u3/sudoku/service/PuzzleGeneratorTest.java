package com.u3.sudoku.service;

import com.u3.sudoku.model.SudokuBoard;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PuzzleGeneratorTest {

    private final PuzzleGenerator generator =
            new PuzzleGenerator(
                    new SudokuSolverService());

    @Test
    void shouldGeneratePuzzle() {

        SudokuBoard board =
                generator.generatePuzzle();

        assertNotNull(board);
    }

    @Test
    void shouldContainEmptyCells() {

        SudokuBoard board =
                generator.generatePuzzle();

        int emptyCells = 0;

        for (int[] row :
                board.getCurrentGrid()) {

            for (int value : row) {

                if (value == 0) {
                    emptyCells++;
                }
            }
        }

        assertTrue(emptyCells > 0);
    }

    @Test
    void shouldCreateFixedCells() {

        SudokuBoard board =
                generator.generatePuzzle();

        boolean foundFixed = false;

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board.isFixed(row, col)) {

                    foundFixed = true;
                    break;
                }
            }
        }

        assertTrue(foundFixed);
    }
}