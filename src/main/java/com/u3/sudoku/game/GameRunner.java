package com.u3.sudoku.game;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class GameRunner implements CommandLineRunner {

    private final SudokuGame sudokuGame;

    public GameRunner(
            SudokuGame sudokuGame) {

        this.sudokuGame = sudokuGame;
    }

    @Override
    public void run(String... args) {

        sudokuGame.start();
    }
}