package com.u3.sudoku.service;

import com.u3.sudoku.iModels.ISudokuSolverService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SudokuSolverService implements ISudokuSolverService {

    private static final int SIZE = 9;

    @Override
    public int[][] generateSolvedBoard() {

        int[][] board = new int[SIZE][SIZE];

        fillBoard(board);

        return board;
    }

    private boolean fillBoard(int[][] board) {

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {

                if (board[row][col] == 0) {

                    List<Integer> numbers = shuffledNumbers();

                    for (Integer num : numbers) {

                        if (isValid(board, row, col, num)) {

                            board[row][col] = num;

                            if (fillBoard(board)) {
                                return true;
                            }

                            board[row][col] = 0;
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    private List<Integer> shuffledNumbers() {

        List<Integer> numbers = new ArrayList<>();

        for (int i = 1; i <= 9; i++) {
            numbers.add(i);
        }

        Collections.shuffle(numbers);

        return numbers;
    }

    private boolean isValid(
            int[][] board,
            int row,
            int col,
            int num) {

        for (int i = 0; i < SIZE; i++) {

            if (board[row][i] == num) {
                return false;
            }

            if (board[i][col] == num) {
                return false;
            }
        }

        int boxRow = row - row % 3;
        int boxCol = col - col % 3;

        for (int r = boxRow; r < boxRow + 3; r++) {

            for (int c = boxCol; c < boxCol + 3; c++) {

                if (board[r][c] == num) {
                    return false;
                }
            }
        }

        return true;
    }
}