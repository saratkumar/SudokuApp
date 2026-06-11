# Sudoku Command Line Application

A command-line Sudoku game built using Java 21 and Spring Boot.

The application generates a Sudoku puzzle dynamically, allows users to play through the console, validates moves, provides hints, and detects puzzle completion.

---

# Features

- Dynamic Sudoku puzzle generation
- 30 pre-filled clues (approximately)
- Place numbers into cells
- Clear previously entered values
- Request hints
- Validate current board
- Prevent modification of pre-filled cells
- Detect puzzle completion
- Command-line user interface
- Unit and integration tests

---

# Technologies

- Java 21
- Spring Boot 3.x
- Maven
- JUnit 5
- JaCoCo

---

# Architecture

The application follows a layered architecture:

```text
com.u3.sudoku

├── game
│   ├── GameRunner
│   └── SudokuGame
├── iModels
│   ├── ICompletionService
│   ├── IHintService
│   ├── IPuzzleGenerator
│   ├── ISudokuSolverService
│   └── ISudokuValidatorService
│   
├── model
│   ├── Cell
│   ├── Position
│   ├── SudokuBoard
│   └── ValidationResult
│
├── service
│   ├── PuzzleGenerator
│   ├── SudokuSolverService
│   ├── SudokuValidator
│   ├── HintService
│   └── CompletionService
│
├── iModels
│   ├── IPuzzleGenerator
│   ├── ISudokuSolverService
│   ├── ISudokuValidatorService
│   ├── IHintService
│   └── ICompletionService
│
└── view
    └── ConsolePrinter
```

---

# Design Decisions

## Dynamic Puzzle Generation

The puzzle is generated at runtime using a two-step approach:

1. Generate a valid completed Sudoku board using recursive backtracking.
2. Remove cells randomly to create a playable puzzle.

This ensures every game starts with a different puzzle.

---

## Validation

The application validates:

- Rows
- Columns
- 3×3 Sub-grids

Validation is performed on demand using the `check` command.

---

## Hint System

The hint system reveals one correct value from the solution board and updates the current puzzle.

---

# SOLID Principles

The implementation applies SOLID principles where appropriate for a small console application.

This improves testability and maintainability.

---

# Running the Application

## Prerequisites

- Java 21
- Maven 3.9+

Verify installation:

```bash
java -version
mvn -version
```

---

## Build

```bash
mvn clean install
```

---

## Run

```bash
mvn spring-boot:run
```

---

# Commands

## Enter a Value

```text
A3 4
```

Places number 4 into cell A3.

---

## Clear a Cell

```text
C5 clear
```

Clears the value entered into C5.

---

## Request a Hint

```text
hint
```

Reveals one correct value.

---

## Validate Board

```text
check
```

Checks for:

- Duplicate values in rows
- Duplicate values in columns
- Duplicate values in sub-grids

---

## Quit

```text
quit
```

Exits the game.

---

# Example Session

```text
Welcome to Sudoku!

    1 2 3 4 5 6 7 8 9
 A 5 3 _ _ 7 _ _ _ _
 B 6 _ _ 1 9 5 _ _ _
 C _ 9 8 _ _ _ _ 6 _
 ...

Enter command:
A3 4

Move accepted.

Enter command:
check

No rule violations detected.

Enter command:
hint

Hint: Cell E5 = 5
```

---

# Testing

Run all tests:

```bash
mvn test
```

---

# Test Coverage

Coverage is generated using JaCoCo.

Generate report:

```bash
mvn clean test jacoco:report
```

Coverage report:

```text
target/site/jacoco/index.html
```

---

# Assumptions

- Numbers must be between 1 and 9.
- Pre-filled cells cannot be modified.
- The generated puzzle is always valid.
- Dynamic puzzle generation does not currently guarantee a unique solution after cell removal.
- The game ends when the current board matches the generated solution board.

---

# Future Enhancements

Potential improvements include:

- Difficulty levels (Easy / Medium / Hard)
- Guaranteed unique-solution puzzles
- Command pattern implementation
- Save and load game state
- REST API version
- Web UI version

---

# Author

Sudoku Command Line Application
Java 21 + Spring Boot