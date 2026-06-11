package com.u3.sudoku.service;

import com.u3.sudoku.model.ValidationResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuValidatorTest {

    private final SudokuValidator validator =
            new SudokuValidator();

    @Test
    void shouldDetectDuplicateRow() {

        int[][] board =
                new int[9][9];

        board[0][0] = 5;
        board[0][1] = 5;

        ValidationResult result =
                validator.validate(board);

        assertFalse(result.valid());
    }

    @Test
    void shouldDetectDuplicateColumn() {

        int[][] board =
                new int[9][9];

        board[0][0] = 8;
        board[1][0] = 8;

        ValidationResult result =
                validator.validate(board);

        assertFalse(result.valid());
    }

    @Test
    void shouldDetectDuplicateSubgrid() {

        int[][] board =
                new int[9][9];

        board[0][0] = 3;
        board[1][1] = 3;

        ValidationResult result =
                validator.validate(board);

        assertFalse(result.valid());
    }

    @Test
    void shouldReturnValidBoard() {

        int[][] board =
                new SudokuSolverService()
                        .generateSolvedBoard();

        ValidationResult result =
                validator.validate(board);

        assertTrue(result.valid());
    }
}