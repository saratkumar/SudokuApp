package com.u3.sudoku.game;

import com.u3.sudoku.iModels.*;
import com.u3.sudoku.model.SudokuBoard;
import com.u3.sudoku.model.ValidationResult;
import com.u3.sudoku.view.ConsolePrinter;
import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class SudokuGame {

    private final IPuzzleGenerator generator;
    private final ISudokuValidatorService validator;
    private final IHintService hintService;
    private final ICompletionService completionService;
    private final ConsolePrinter printer;


    public SudokuGame(
            IPuzzleGenerator generator,
            ISudokuValidatorService validator,
            IHintService hintService,
            ICompletionService completionService,
            ConsolePrinter printer) {

        this.generator = generator;
        this.validator = validator;
        this.hintService = hintService;
        this.completionService = completionService;
        this.printer = printer;
    }

    public void start() {

        SudokuBoard board =
                generator.generatePuzzle();

        Scanner scanner =
                new Scanner(System.in);

        System.out.println(
                "Here is your puzzle:");

        while (true) {

            printer.printBoard(board);

            if (completionService.isCompleted(board)) {

                System.out.println("You have successfully completed the Sudoku puzzle! Press any key to play again...");
                scanner.nextLine();
                start();
                break;
            }

            System.out.println(
                    "Enter command (e.g., A3 4, C5 clear, hint, check, quit):");

            String input =
                    scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            if ("quit".equalsIgnoreCase(input)) {
                break;
            }

            if ("hint".equalsIgnoreCase(input)) {

                System.out.println(
                        hintService.revealHint(board));

                continue;
            }

            if ("check".equalsIgnoreCase(input)) {

                ValidationResult result =
                        validator.validate(
                                board.getCurrentGrid());

                System.out.println(
                        result.message());

                continue;
            }

            processMove(input, board);
        }
    }

    public void processMove(
            String input,
            SudokuBoard board) {

        try {

            String[] parts =
                    input.split("\\s+");

            if (parts.length != 2) {

                System.out.println(
                        "Invalid command.");

                return;
            }

            String cell =
                    parts[0].toUpperCase();

            int row =
                    cell.charAt(0) - 'A';

            int col =
                    Character.getNumericValue(
                            cell.charAt(1)) - 1;

            if (row < 0 || row > 8 ||
                    col < 0 || col > 8) {

                System.out.println(
                        "Invalid cell reference.");

                return;
            }

            if (board.isFixed(row, col)) {

                System.out.println(
                        "Invalid move. "
                                + cell
                                + " is pre-filled.");

                return;
            }

            if ("clear".equalsIgnoreCase(parts[1])) {

                board.setValue(
                        row,
                        col,
                        0);

                System.out.println(
                        "Cell cleared.");

                return;
            }

            int value =
                    Integer.parseInt(parts[1]);

            if (value < 1 || value > 9) {

                System.out.println(
                        "Number must be between 1 and 9.");

                return;
            }

            board.setValue(
                    row,
                    col,
                    value);

            System.out.println(
                    "Move accepted.");

        }
        catch (Exception ex) {

            System.out.println(
                    "Invalid command.");
        }
    }
}