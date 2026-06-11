package com.u3.sudoku.service;

import com.u3.sudoku.iModels.IHintService;
import com.u3.sudoku.model.SudokuBoard;
import org.springframework.stereotype.Service;

@Service
public class HintService implements IHintService {

    @Override
    public String revealHint(
            SudokuBoard board) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board.getValue(row, col) == 0) {

                    int correctValue =
                            board.getSolutionGrid()[row][col];

                    board.setValue(
                            row,
                            col,
                            correctValue);

                    return "Hint: Cell "
                            + (char) ('A' + row)
                            + (col + 1)
                            + " = "
                            + correctValue;
                }
            }
        }

        return "No hints available.";
    }
}