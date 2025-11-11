package ypa.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * We define a house in killer sudoku to be any non-repeating set of N cells with a sum of S.
 * This naturally includes cages, but also rows, columns, and nonets as even though
 * they don't explicitly need to sum to a certain value, their sum is still fixed (45).
 * 
 * The location and specification of a house are immutable.
 * The group of cells is mutable, and set cell-by-cell during construction.
 * 
 * <ol>
 * <li>Constructor sets location and specification.
 * <li>During puzzle set-up, cells are associated.
 * <li>During solving, all cells have been associated (see invariant Size),
 *  and should not change any more.
 * </ol>
 * 
 * @inv Size: {@code this.getCount() == this.specification.getSize()}
 * 
 * @author Jekabs Gritans
 */
public class House extends AbstractGroup {

    /** The location. */
    private final Location location;

    /** The specification. */
    private final HouseSpec specification;

    /**
     * Constructs a {@code House} for a given location and specification.
     * 
     * @param location the top-left cell of the house
     * @param specification the specification of the house
     * @pre {@code specification != null}
     */
    public House(Location location, HouseSpec specification) {
        this.location = location;
        this.specification = specification;
    }

    /**
     * Constructs a {@code House} from a given scanner.
     * 
     * @param scanner the given scanner
     */
    public House(Scanner scanner) {
        this.location = new Location(scanner);
        this.specification = new HouseSpec(scanner);
    }

    public Location getLocation() {
        return location;
    }

    public HouseSpec getSpecification() {
        return specification;
    }

    /**
     * Adds a given empty cell.
     * 
     * @param cell the cell to add
     * @pre {@code cell.isEmpty()}
     */
    @Override
    public void add(final Cell cell) {
        if (!cell.isEmpty()) {
            throw new IllegalArgumentException(getClass().getSimpleName()
                    + ".add().pre failed: cell is not empty");
        }
        super.add(cell);
    }

    @Override
    public boolean isValid() {
        for (Cell cell: this) {
            if (!cell.isEmpty() && this.getStateCount(cell.getState()) > 1) {
                return false;
            }
        }
        final int total = this.getTotal();
        final int emptyCount = this.getStateCount(Cell.EMPTY);
        final int expectedSum = this.specification.getSum();
        if (total + emptyCount > expectedSum) {
            // sum of digits filled in is too high
            // N.B. empty cells will contain at least a 1
            return false;
        }
        return emptyCount != 0 || total == expectedSum;
    }

    @Override
    public String toString() {
        return String.format("%s %s", location, specification);
    }

    /**
     * Returns a list of rows in the Killer Sudoku grid.
     */
    static List<House> createRows() {
        List<House> result = new ArrayList<>();

        for (int rowIdx = 0; rowIdx < 9; rowIdx++) {
            Location location = new Location(rowIdx, 0);
            int[] directions = {8}; // starting loc + 8 cells to the right
            int sum = 45; // 1+...+9
            HouseSpec spec = new HouseSpec(sum, directions);
            result.add(new House(location, spec));
        }

        return result;
    }

    /**
     * Returns a list of columns in the Killer Sudoku grid.
     */
    static List<House> createColumns() {
        List<House> result = new ArrayList<>();

        for (int colIdx = 0; colIdx < 9; colIdx++) {
            Location location = new Location(0, colIdx);
            int[] directions = {0, 8}; // starting loc + 0 cells to the right + 8 cells down
            int sum = 45; // 1+...+9
            HouseSpec spec = new HouseSpec(sum, directions);
            result.add(new House(location, spec));
        }

        return result;
    }

    /**
     * Returns a list of nonets in the Killer Sudoku grid.
     */
    static List<House> createNonets() {
        List<House> result = new ArrayList<>();

        for (int rowIdx = 0; rowIdx < 3; rowIdx++) {
            for (int colIdx = 0; colIdx < 3; colIdx++) {
                Location location = new Location(rowIdx * 3, colIdx * 3);
                int[] directions = {2, 1, -2, 1, 2}; // 3x3 square
                int sum = 45; // 1+...+9
                HouseSpec spec = new HouseSpec(sum, directions);
                result.add(new House(location, spec));
            }
        }
        return result;
    }

    /**
     * Reads a list of cages from a given scanner.
     * 
     * @param scanner the given scanner
     * @return a list of cages
     */
    static List<House> scanCages(Scanner scanner) {
        List<House> result = new ArrayList<>();
        Pattern original = scanner.delimiter();
        scanner.skip("\\p{javaWhitespace}*");
        scanner.useDelimiter("");
        while (scanner.hasNext("[a-zA-Z]")) {
            scanner.useDelimiter(original);
            try {
                result.add(new House(scanner));
            } catch (Exception e) {
                throw new IllegalArgumentException(House.class.getSimpleName()
                 + ".scanEntries(Scanner).pre failed: after " + result.size() + " entries");
            }
            scanner.skip("\\p{javaWhitespace}*");
            scanner.useDelimiter("");
        }
        scanner.useDelimiter(original);
        return result;
    }

}
