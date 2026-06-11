package com.u3.sudoku.iModels;

import com.u3.sudoku.model.SudokuBoard;

public interface ICompletionService {

    boolean isCompleted(SudokuBoard board);
}
