package com.u3.sudoku;

import com.u3.sudoku.model.SudokuBoard;
import com.u3.sudoku.service.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuFlowTest {

    @Test
    void shouldGenerateValidateHintFlow() {

        PuzzleGenerator generator =
                new PuzzleGenerator(
                        new SudokuSolverService());

        SudokuBoard board = generator.generatePuzzle();

        HintService hintService =
                new HintService();

        hintService.revealHint(board);

        SudokuValidator validator =
                new SudokuValidator();

        assertTrue(
                validator.validate(
                        board.getCurrentGrid())
                        .valid());
    }
}