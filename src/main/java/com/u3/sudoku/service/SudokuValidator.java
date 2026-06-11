package com.u3.sudoku.service;

import com.u3.sudoku.iModels.ISudokuValidatorService;
import com.u3.sudoku.model.ValidationResult;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class SudokuValidator implements ISudokuValidatorService {

    @Override
    public ValidationResult validate(
            int[][] grid) {

        ValidationResult rowCheck =
                validateRows(grid);

        if (!rowCheck.valid()) {
            return rowCheck;
        }

        ValidationResult columnCheck =
                validateColumns(grid);

        if (!columnCheck.valid()) {
            return columnCheck;
        }

        ValidationResult boxCheck =
                validateSubGrids(grid);

        if (!boxCheck.valid()) {
            return boxCheck;
        }

        return ValidationResult.success();
    }

    private ValidationResult validateRows(
            int[][] grid) {

        for (int row = 0; row < 9; row++) {

            Set<Integer> seen =
                    new HashSet<>();

            for (int col = 0; col < 9; col++) {

                int value =
                        grid[row][col];

                if (value == 0) {
                    continue;
                }

                if (!seen.add(value)) {

                    return ValidationResult.failure(
                            "Number "
                                    + value
                                    + " already exists in Row "
                                    + (char) ('A' + row)
                                    + "."
                    );
                }
            }
        }

        return ValidationResult.success();
    }

    private ValidationResult validateColumns(
            int[][] grid) {

        for (int col = 0; col < 9; col++) {

            Set<Integer> seen =
                    new HashSet<>();

            for (int row = 0; row < 9; row++) {

                int value =
                        grid[row][col];

                if (value == 0) {
                    continue;
                }

                if (!seen.add(value)) {

                    return ValidationResult.failure(
                            "Number "
                                    + value
                                    + " already exists in Column "
                                    + (col + 1)
                                    + "."
                    );
                }
            }
        }

        return ValidationResult.success();
    }

    private ValidationResult validateSubGrids(
            int[][] grid) {

        for (int boxRow = 0;
             boxRow < 9;
             boxRow += 3) {

            for (int boxCol = 0;
                 boxCol < 9;
                 boxCol += 3) {

                Set<Integer> seen =
                        new HashSet<>();

                for (int row = boxRow;
                     row < boxRow + 3;
                     row++) {

                    for (int col = boxCol;
                         col < boxCol + 3;
                         col++) {

                        int value =
                                grid[row][col];

                        if (value == 0) {
                            continue;
                        }

                        if (!seen.add(value)) {

                            return ValidationResult.failure(
                                    "Number "
                                            + value
                                            + " already exists in the same 3x3 subgrid."
                            );
                        }
                    }
                }
            }
        }

        return ValidationResult.success();
    }
}