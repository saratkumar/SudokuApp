package com.u3.sudoku.service;

import com.u3.sudoku.iModels.ICompletionService;
import com.u3.sudoku.model.SudokuBoard;
import org.springframework.stereotype.Service;

@Service
public class CompletionService implements ICompletionService {

    @Override
    public boolean isCompleted(
            SudokuBoard board) {

        int[][] current =
                board.getCurrentGrid();

        int[][] solution =
                board.getSolutionGrid();

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (current[row][col]
                        != solution[row][col]) {

                    return false;
                }
            }
        }

        return true;
    }
}