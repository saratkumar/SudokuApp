package com.u3.sudoku.model;

public class SudokuBoard {

    private final int[][] currentGrid;
    private final int[][] solutionGrid;
    private final boolean[][] fixedCells;

    public SudokuBoard(
            int[][] currentGrid,
            int[][] solutionGrid,
            boolean[][] fixedCells) {

        this.currentGrid = currentGrid;
        this.solutionGrid = solutionGrid;
        this.fixedCells = fixedCells;
    }

    public int getValue(
            int row,
            int column) {

        return currentGrid[row][column];
    }

    public void setValue(
            int row,
            int column,
            int value) {

        currentGrid[row][column] = value;
    }

    public boolean isFixed(
            int row,
            int column) {

        return fixedCells[row][column];
    }

    public int[][] getCurrentGrid() {
        return currentGrid;
    }

    public int[][] getSolutionGrid() {
        return solutionGrid;
    }
}