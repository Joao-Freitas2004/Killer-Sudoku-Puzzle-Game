package ypa.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Scanner;
import java.util.List;

/**
 * Test cases for {@code House}.
 * 
 * @author Jekabs Gritans
 */
public class HouseTest {
    
    /**
     * Tests constructor, and toString.
     */
    @Test
    public void testConstructor() {
        System.out.println("House");
        String expResult = "a 1 45 1 8";
        Scanner scanner = new Scanner(expResult);
        House instance = new House(scanner);
        assertEquals(instance.toString(), expResult);
    }
    
    /**
     * Tests createRows.
     */
    @Test
    public void testCreateRows() {
        System.out.println("createRows");
        List<House> result = House.createRows();
        assertEquals(9, result.size());

        String[] expected = {
            "a 0 45 1 8",
            "b 0 45 1 8",
            "c 0 45 1 8",
            "d 0 45 1 8",
            "e 0 45 1 8",
            "f 0 45 1 8",
            "g 0 45 1 8",
            "h 0 45 1 8",
            "i 0 45 1 8"
        };

        for (int i = 0; i < 9; i++) {
            assertEquals(expected[i], result.get(i).toString());
        }
    }

    /**
     * Tests createColumns.
     */
    @Test
    public void testCreateColumns() {
        System.out.println("createColumns");
        List<House> result = House.createColumns();
        assertEquals(9, result.size());

        String[] expected = {
            "a 0 45 2 0 8",
            "a 1 45 2 0 8",
            "a 2 45 2 0 8",
            "a 3 45 2 0 8",
            "a 4 45 2 0 8",
            "a 5 45 2 0 8",
            "a 6 45 2 0 8",
            "a 7 45 2 0 8",
            "a 8 45 2 0 8"
        };

        for (int i = 0; i < 9; i++) {
            assertEquals(expected[i], result.get(i).toString());
        }
    }

    /**
     * Tests createNonets.
     */
    @Test
    public void testCreateNonets() {
        System.out.println("createNonets");
        List<House> result = House.createNonets();
        assertEquals(9, result.size());
        
        // 2 right, 1 down, 2 left, 1 down, 2 right
        // NB: this is only one way to create the nonets
        String[] expected = {
            "a 0 45 5 2 1 -2 1 2",
            "a 3 45 5 2 1 -2 1 2",
            "a 6 45 5 2 1 -2 1 2",
            "d 0 45 5 2 1 -2 1 2",
            "d 3 45 5 2 1 -2 1 2",
            "d 6 45 5 2 1 -2 1 2",
            "g 0 45 5 2 1 -2 1 2",
            "g 3 45 5 2 1 -2 1 2",
            "g 6 45 5 2 1 -2 1 2"
        };

        for (int i = 0; i < 9; i++) {
            assertEquals(expected[i], result.get(i).toString());
        }
    }

    /**
     * Tests scanCages.
     */
    @Test
    public void testScanCages() {
        System.out.println("scanCages");

        String[] cages = {
            "a 0 5 0",
            "b 1 5 1 2",
            "c 2 6 2 0 -2",
            "d 3 7 3 1 -1 -1"
        };

        String expResult = String.join("\n", cages);
        Scanner scanner = new Scanner(expResult);
        List<House> result = House.scanCages(scanner);
        
        assertEquals(4, result.size());

        assertAll(
            () -> assertEquals(cages[0], result.get(0).toString()),
            () -> assertEquals(cages[1], result.get(1).toString()),
            () -> assertEquals(cages[2], result.get(2).toString()),
            () -> assertEquals(cages[3], result.get(3).toString())
        );
    }

    /**
     * Test isValid().
     */
    @Test
    public void testIsValid() {
        System.out.println("isValid");
        String houseStr = "a 0 9 1 2"; // row of 3 cells with sum 9
        Scanner scanner = new Scanner(houseStr);
        House house = new House(scanner);

        Cell[] cells = new Cell[] {
            new Cell(Cell.EMPTY),
            new Cell(Cell.EMPTY),
            new Cell(Cell.EMPTY)
        };

        for (Cell cell : cells) {
            house.add(cell);
            cell.add(house);
        }

        assertTrue(house.isValid(), "isValid, all 3 empty");
        cells[0].setState(8);
        assertFalse(house.isValid(), "isValid, 2 empty, too high");
        cells[0].setState(1);
        assertTrue(house.isValid(), "isValid, 2 empty, not too high");
        cells[1].setState(2);
        assertTrue(house.isValid(), "isValid, 1 empty, not too high");
        cells[2].setState(6);
        assertTrue(house.isValid(), "isValid, no empty, sum OK");
        cells[2].setState(7);
        assertFalse(house.isValid(), "isValid, no empty, sum too high");
        cells[2].setState(5);
        assertFalse(house.isValid(), "isValid, no empty, sum too low");
    }
}
