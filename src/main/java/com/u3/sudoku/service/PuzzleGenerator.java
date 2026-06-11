package com.u3.sudoku.service;

import com.u3.sudoku.iModels.IPuzzleGenerator;
import com.u3.sudoku.iModels.ISudokuSolverService;
import com.u3.sudoku.model.SudokuBoard;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PuzzleGenerator implements IPuzzleGenerator {

    private final ISudokuSolverService solverService;

    public PuzzleGenerator(
            ISudokuSolverService solverService) {

        this.solverService = solverService;
    }

    @Override
    public SudokuBoard generatePuzzle() {

        int[][] solution =
                solverService.generateSolvedBoard();

        int[][] puzzle =
                copyBoard(solution);

        removeCells(puzzle, 51);

        boolean[][] fixedCells =
                buildFixedCells(puzzle);

        return new SudokuBoard(
                puzzle,
                solution,
                fixedCells);
    }

    private void removeCells(
            int[][] board,
            int count) {

        Random random = new Random();

        while (count > 0) {

            int row = random.nextInt(9);
            int col = random.nextInt(9);

            if (board[row][col] != 0) {

                board[row][col] = 0;

                count--;
            }
        }
    }

    private int[][] copyBoard(
            int[][] source) {

        int[][] copy = new int[9][9];

        for (int row = 0; row < 9; row++) {

            System.arraycopy(
                    source[row],
                    0,
                    copy[row],
                    0,
                    9);
        }

        return copy;
    }

    private boolean[][] buildFixedCells(
            int[][] puzzle) {

        boolean[][] fixed =
                new boolean[9][9];

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                fixed[row][col] =
                        puzzle[row][col] != 0;
            }
        }

        return fixed;
    }


}