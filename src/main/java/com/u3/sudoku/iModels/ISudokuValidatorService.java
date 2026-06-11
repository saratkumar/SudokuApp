package com.u3.sudoku.iModels;

import com.u3.sudoku.model.ValidationResult;

public interface ISudokuValidatorService {

    ValidationResult validate(int[][] grid);
}
