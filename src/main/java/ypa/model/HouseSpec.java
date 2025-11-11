package ypa.model;

import java.util.Scanner;

/**
 * Specification for a killer sudoku house, consisting of a sum and a list
 * of directions to take to traverse all cells in the house, as well as the
 * number of cells in the house which is just the sum of the directions + 1.
 * (immutable)
 * 
 * @inv NonNegative: {@code 0 <= getSum() && 0 <= getSize()}
 * 
 * 
 * @author Jekabs Gritans
 */
public class HouseSpec {
    
    /** The sum. */
    private final int sum;

    /** The number of cells in the house. */
    private final int size;

    /**
     * The directions to traverse the house. 
     * These are of the form {dx1, dy1, dx2, dy2, ...}
     * e.g. 
     * <ul>
     * <li> a single cell {} (just the starting cell)
     * <li> a horizontal row of 3 cells {2}
     * <li> a vertical column of 3 cells {0, -2}
     * <li> a diagonal of 3 cells {1, -1}
     * <li> a 2x2 square {1, -1, -1}
     * </ul>
     */
    private final int[] directions;

    /**
     * Constructs a new {@code HouseSpec} with given sum, size and directions.
     * 
     * @param sum  the given sum
     * @param directions  the given directions
     * @pre the directions array defines a path that does not intersect itself
     */
    public HouseSpec(final int sum, final int[] directions) {
        assert 0 <= sum : "HouseSpec.pre failed: sum " + sum + " < 0";
        assert directions != null : "HouseSpec.pre failed: directions == null";
        this.sum = sum;
        this.size = calculateSize(directions);
        this.directions = directions;
    }

    /**
     * Constructs a new {@code HouseSpec} from a given scanner.
     *  
     * @param scanner  the given scanner
     */
    public HouseSpec(final Scanner scanner) {
        this.sum = scanner.nextInt();
        int numDirections = scanner.nextInt();
        this.directions = new int[numDirections];
        for (int i = 0; i < numDirections; i++) {
            this.directions[i] = scanner.nextInt();
        }
        this.size = calculateSize(directions);
    }

    public int getSum() {
        return sum;
    }

    public int getSize() {
        return size;
    }

    public int[] getDirections() {
        return directions;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(sum).append(" ");
        sb.append(directions.length).append(" ");
        for (int delta : directions) {
            sb.append(delta).append(" ");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /**
     * Calculates the size of the house from the directions.
     * @param directions the given directions
     * @return the size of the house
     */
    private int calculateSize(int[] directions) {
        int size = 1;
        for (int delta : directions) {
            size += Math.abs(delta);
        }
        return size;
    }
}
