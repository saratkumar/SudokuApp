package com.u3.sudoku.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuSolverServiceTest {

    private final SudokuSolverService service =
            new SudokuSolverService();

    @Test
    void shouldGenerateSolvedBoard() {

        int[][] board =
                service.generateSolvedBoard();

        assertEquals(9, board.length);

        for (int row = 0; row < 9; row++) {

            boolean[] seen =
                    new boolean[10];

            for (int col = 0; col < 9; col++) {

                int value = board[row][col];

                assertTrue(value >= 1 && value <= 9);

                seen[value] = true;
            }

            for (int i = 1; i <= 9; i++) {
                assertTrue(seen[i]);
            }
        }
    }
}