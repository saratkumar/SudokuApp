package com.u3.sudoku.view;

import com.u3.sudoku.model.SudokuBoard;
import org.springframework.stereotype.Component;

@Component
public class ConsolePrinter {

    public void printBoard(
            SudokuBoard board) {

        System.out.println();

        System.out.println(
                "    1 2 3 4 5 6 7 8 9");

        for (int row = 0; row < 9; row++) {

            System.out.print(
                    " " + (char)('A' + row) + " ");

            for (int col = 0; col < 9; col++) {

                int value =
                        board.getValue(row, col);

                System.out.print(
                        value == 0
                                ? "_ "
                                : value + " "
                );
            }

            System.out.println();
        }

        System.out.println();
    }
}