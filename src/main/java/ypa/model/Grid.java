package ypa.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * A rectangular grid of cells for a Kakuro puzzle,
 * with the list of hints. A hint consists of a number
 * that is the desired sum of the numbers appearing in
 * a group of horizontally or vertically adjacent cells.
 * Such a group is called an <em>entry</em>.
 *
 * @author Tom Verhoeff (Eindhoven University of Technology)
 */
public class Grid extends AbstractGroup implements Iterable<Cell> {

    /** The grid of cells as a list of rows. */
    private final List<List<Cell>> matrix;

    /** Number of rows. */
    private final int nRows = 9;

    /** Number of columns. */
    private final int nColumns = 9;

    /** The house specifications. */
    private final List<House> columns;
    private final List<House> rows;
    private final List<House> cages;
    private final List<House> nonets;

    /**
     * Constructs a grid from a given scanner.
     *
     * @param scanner the given scanner
     * @throws NullPointerException     if {@code scanner == null}
     * @throws IllegalArgumentException if {@code scanner} does not yield
     *                                  a valid Killer Sudoku puzzle
     * @pre {@code scanner != null} and it delivers a valid puzzle grid
     */
    public Grid(final Scanner scanner) {
        matrix = new ArrayList<>();
        rows = House.createRows();
        columns = House.createColumns();
        cages = House.scanCages(scanner);
        nonets = House.createNonets();

        // Initialize the grid

        // 1. Initialize the matrix to empty cells.
        for (int rowIndex = 0; rowIndex < nRows; rowIndex++) {
            final List<Cell> row = new ArrayList<>();
            matrix.add(row);
            for (int columnIndex = 0; columnIndex < nColumns; columnIndex++) {
                final Cell cell = new Cell(Cell.EMPTY);
                cell.setGrid(this);
                cell.setLocation(new Location(rowIndex, columnIndex));
                row.add(cell);
                associate(cell, this);
            }
        }

        // 2. Associate cells with all houses
        for (House house : getHouses()) {
            Location loc = house.getLocation();
            associate(getCell(loc), house);
            int[] directions = house.getSpecification().getDirections();

            for (int i = 0; i < directions.length; i++) {
                int delta = directions[i];
                int startRow = loc.getRow();
                int startCol = loc.getColumn();
                if (i % 2 == 0) {
                    // horizontal
                    for (int col : rangeExclA(startCol, startCol + delta)) {
                        loc = new Location(startRow, col);
                        associate(getCell(loc), house);
                    }
                } else {
                    // vertical
                    for (int row : rangeExclA(startRow, startRow + delta)) {
                        loc = new Location(row, startCol);
                        associate(getCell(loc), house);
                    }
                }
            }
        }

        if (!scanner.hasNext("=")) {
            return;
        }

        // Read states of non-blocked non-empty cells from scanner
        scanner.skip("=");
        while (scanner.hasNext()) {
            Location location = new Location(scanner);
            scanner.next("=");
            Cell cell = new Cell(scanner); // temporary cell to get state
            this.getCell(location).setState(cell.getState());
        }
    }

    /**
     * Iterates over numbers from a to b even if a > b.
     * Excludes a.
     * @return list of numbers from a to b
     */
    private List<Integer> rangeExclA(int a, int b) {
        List<Integer> result = new ArrayList<>();
        if (a <= b) {
            for (int i = a; i <= b; i++) {
                result.add(i);
            }
        } else {
            for (int i = a; i >= b; i--) {
                result.add(i);
            }
        }
        result.remove(0);
        return result;
    }

    /**
     * Gets the number of columns in this grid.
     *
     * @return number of columns
     */
    public int getColumnCount() {
        return nColumns;
    }

    /**
     * Gets the number of rows in this grid.
     *
     * @return number of rows
     */
    public int getRowCount() {
        return nRows;
    }

    /**
     * Gets the cell at given coordinates.
     *
     * @param rowIndex    the row coordinate to get from
     * @param columnIndex the column coordinate to get from
     * @return cell at {@code rowIndex, columnIndex}
     * @pre {@code 0 <= rowIndex < getRows() &&
     *   0 <= columnIndex < getColumns()}
     * @post {@code \result = cells[rowIndex, columnIndex]}
     */
    public Cell getCell(final int rowIndex, final int columnIndex) {
        return matrix.get(rowIndex).get(columnIndex);
    }

    /**
     * Gets the cell at given location.
     *
     * @param location the location to get from
     * @return cell at {@code rowIndex, columnIndex}
     * @pre location appears in grid
     * @post {@code \result == } cell at location
     */
    public Cell getCell(final Location location) {
        return getCell(location.getRow(), location.getColumn());
    }

    public List<House> getColumns() {
        return columns;
    }

    public List<House> getRows() {
        return rows;
    }

    public List<House> getNonets() {
        return nonets;
    }

    public List<House> getCages() {
        return cages;
    }

    /**
     * Returns all houses in this grid, i.e., columns, rows, and cages.
     * 
     * @return list of houses
     */
    public List<House> getHouses() {
        List<House> result = new ArrayList<>();
        result.addAll(columns);
        result.addAll(rows);
        result.addAll(nonets);
        result.addAll(cages);
        return result;
    }

    /**
     * Puts a cell in a group.
     *
     * @param cell  the cell to put
     * @param group the group to put into
     * @throws IllegalArgumentException if precondition violated
     * @pre {@code cell != null && group != null &&
     *   ! cell.isElementOf(group) && ! group.contains(cell)}
     * @post {@code group.contains(cell)}
     */
    public static void associate(
            final Cell cell, final AbstractGroup group)
            throws IllegalArgumentException {
        if (cell == null) {
            throw new IllegalArgumentException(Grid.class.getSimpleName()
                    + ".associate.pre failed: cell == null");
        }
        if (group == null) {
            throw new IllegalArgumentException(Grid.class.getSimpleName()
                    + ".associate.pre failed: group == null");
        }
        if (cell.isContainedIn(group)) {
            throw new IllegalArgumentException(Grid.class.getSimpleName()
                    + ".associate.pre failed: cell is already associated with group");
        }
        if (group.contains(cell)) {
            throw new IllegalArgumentException(Grid.class.getSimpleName()
                    + ".associate.pre failed: group already contains cell");
        }
        group.add(cell);
        cell.add(group);
    }

    /**
     * Checks whether this grid is full (no more empty cells).
     *
     * @return whether this grid is full
     */
    public boolean isFull() {
        return this.getStateCount(Cell.EMPTY) == 0;
    }

    /**
     * Checks whether this grid is valid.
     *
     * @return whether this is valid
     */
    @Override
    public boolean isValid() {
        for (House house : getHouses()) {
            if (!house.isValid()) {
                System.out.println(house);
                return false;
            }
        }
        return true;
    }

    /**
     * Clears all cells.
     *
     * @post {@code \forall Cell cell : cells; cell.isEmpty())}
     */
    public void clear() {
        for (final Cell cell : this) {
            cell.setState(Cell.EMPTY);
        }
    }

    /**
     * Returns cages as a string.
     *
     * @return string representation of the entries
     */
    public String cagesAsString() {
        StringBuilder result = new StringBuilder();
        for (House cage : cages) {
            result.append(cage).append("\n");
        }
        return result.toString();
    }

    /**
     * Converts the grid of cell states to a string in 2D layout.
     *
     * @return string representation of {@code this.matrix}
     */
    public String gridAsString() {
        final StringBuilder result = new StringBuilder();
        for (List<Cell> row : matrix) {
            for (Cell cell : row) {
                result.append(" ");
                result.append(cell.toString());
            }
            result.append("\n");
        }
        return result.toString();
    }

    /**
     * Converts this grid to a string.
     *
     * @return string representation of this
     */
    @Override
    public String toString() {
        final StringBuilder result = new StringBuilder();
        result.append(this.cagesAsString());
        final StringBuilder separator = new StringBuilder("=\n");
        for (List<Cell> row : matrix) {
            for (Cell cell : row) {
                if (!cell.isEmpty()) {
                    result.append(separator);
                    separator.setLength(0);
                    result.append(cell.getLocation());
                    result.append(" = ");
                    result.append(cell);
                    result.append("\n");
                }
            }
        }
        return result.toString();
    }

}
