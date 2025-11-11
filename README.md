# Killer Sudoku Puzzle Game

Group Assignment 2024

## Description
Killer Sudoku is a logic-based combinatorial number-placement puzzle. It combines elements of Sudoku and Kakuro. The objective is to fill a 9x9 grid with digits so that each column, each row, and each of the nine 3x3 subgrids contain all of the digits from 1 to 9. Additionally, the grid includes cages, which are outlined areas that include a sum, and the numbers within each cage must add up to that sum without repeating any numbers within the cage.

For more information, you can refer to [Wikipedia](https://en.wikipedia.org/wiki/Killer_sudoku).

## Use Case
To play Killer Sudoku Puzzle Game, follow these steps:

1. Run the `MainFrame` class to start the application.
2. Load a puzzle file by clicking `File -> Open` and selecting one of the provided puzzle files (e.g., `example_sudoku.zgr`).
3. The puzzle will be displayed on the GUI. Click on a cell to select it, then enter a number (1-9) to fill the cell.
4. Continue filling cells while respecting the Sudoku and cage sum rules.
5. Once the puzzle is correctly solved, a congratulatory message will appear and all numbers will turn white.

There are several additional features, such as:
 - Undo, to remove the latest move.
 - Redo, to reverse the undo.
 - Clear, to remove all moves.
 - Solve, to solve the whole game.
 - Apply reasoning, to check for possible solutions for a single cell.
 - Help, for instructions.

You can use example_sudoku to play test, this is the corresponding solution for ease of testing:
![image](https://github.com/TUe-MCS-2IRR00/2irr00-graded-assignment-graded-assignment-2irr00-2024-35/assets/86353968/b6f6ef72-854f-4bbc-9003-4d51328b5cdf)


## Design Patterns
- We use the already existing implementation of the Command pattern to update cell states.
- The Composite pattern allows us to group commands and reasoning strategies.
- Not changing the interface allows us to use the existing backtracking solver as the validation of puzzle states is abstracted away and the set command remains unchanged.
- `Reasoner` is an abstract strategy. The concrete implementations of Reasoner also make use of the Template design pattern (e.g. EmptyCellReasoner is a template with an overrideable `apply2cell` method
- The existing Observer pattern allows us to implement our own groups (i.e. rows, columns, nonets, and cages) which only have to define validity checking. Having initialized (possibly overlapping) groups with cells, changes in cell states automatically notify their groups.