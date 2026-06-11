package com.u3.sudoku.service;

import com.u3.sudoku.model.SudokuBoard;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompletionServiceTest {

    private final CompletionService service =
            new CompletionService();

    @Test
    void shouldReturnTrueForCompletedBoard() {

        int[][] board =
                new SudokuSolverService()
                        .generateSolvedBoard();

        SudokuBoard sudokuBoard =
                new SudokuBoard(
                        board,
                        board,
                        new boolean[9][9]);

        assertTrue(
                service.isCompleted(
                        sudokuBoard));
    }

    @Test
    void shouldReturnFalseForIncompleteBoard() {

        SudokuBoard board =
                new PuzzleGenerator(
                        new SudokuSolverService())
                        .generatePuzzle();

        assertFalse(
                service.isCompleted(board));
    }
}