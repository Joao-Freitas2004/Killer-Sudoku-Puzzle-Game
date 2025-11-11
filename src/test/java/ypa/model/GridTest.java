package ypa.model;

import org.junit.jupiter.api.Test;
import java.util.List;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Smoke tests for class {@code Grid}.
 *
 * @author Tom Verhoeff (Eindhoven University of Technology)
 */
public class GridTest {

    /**
     * Tests constructor.
     */
    @Test
    public void testGrid() {
        System.out.println("Grid constructor, plain");
        String expResult = """
                a 0 5 0
                b 1 6 1 2
                """;
        String expMatrix = """
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                """;
        final Grid instance;
        instance = new Grid(new Scanner(expResult));
        System.out.println(instance);
        System.out.println(instance.gridAsString());
        assertAll(
                () -> assertEquals(9, instance.getRowCount(), "getRowCount"),
                () -> assertEquals(9, instance.getColumnCount(), "getColumnCount"),
                () -> assertEquals(expResult, instance.cagesAsString(), "cagesAsString"),
                () -> assertEquals(expMatrix, instance.gridAsString(), "matrixAsString"),
                () -> assertEquals(81, instance.getStateCount(Cell.EMPTY), "# empty cells"),
                () -> assertFalse(instance.isFull(), "isFull"),
                () -> assertTrue(instance.isValid(), "isValid")
        );

        // check that correct cells are added to cages
        final List<House> cages = instance.getCages();
        instance.getCell(0, 0).setState(5);
        assertTrue(cages.get(0).isValid(), "cage 0 valid");
        assertEquals(cages.get(0).getCount(), 1, "cage 0 count");

        instance.getCell(1, 1).setState(1);
        instance.getCell(1, 2).setState(2);
        instance.getCell(1, 3).setState(3);
        assertTrue(cages.get(1).isValid(), "cage 1 valid");
        assertEquals(cages.get(1).getCount(), 3, "cage 1 count");
    }

    /**
     * Tests constructor with initialization of non-blocked cells.
     */
    @Test
    public void testGrid2() {
        System.out.println("Grid constructor, with extra initialized cell");
        String expResult = """
                a 0 5 0
                b 1 5 1 2
                =
                a 3 = 1
                c 1 = 9
                """;
        
        String expMatrix = """
                 . . . 1 . . . . .
                 . . . . . . . . .
                 . 9 . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                 . . . . . . . . .
                """;

        final Grid instance = new Grid(new Scanner(expResult));
        System.out.println(instance);

        assertAll(
                () -> assertEquals(9, instance.getRowCount(), "getRowCount"),
                () -> assertEquals(9, instance.getColumnCount(), "getColumnCount"),
                () -> assertEquals(expResult, instance.toString(), "cagesAsString"),
                () -> assertEquals(expMatrix, instance.gridAsString(), "matrixAsString"),
                () -> assertEquals(79, instance.getStateCount(Cell.EMPTY), "# empty cells"),
                () -> assertEquals(1, instance.getStateCount(9), "# 9 cells"),
                () -> assertEquals(1, instance.getStateCount(1), "# 1 cells"),
                () -> assertFalse(instance.isFull(), "isFull"),
                () -> assertTrue(instance.isValid(), "isValid")
        );
    }

    /**
     * Tests for cages that go in negative direction.
     */
    @Test
    public void testGridNeg() {
        System.out.println("Grid constructor, with negative direction");
        String expResult = """
                b 0 5 3 1 -1 -1
                """;
        final Grid instance = new Grid(new Scanner(expResult));
        assertEquals(4, instance.getCages().get(0).getCount(), "cage 0 count");
    }
}
