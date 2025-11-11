package ypa.model;

import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test cases for {@code HouseSpec}.
 * 
 * @author Jekabs Gritans
 */
public class HouseSpecTest {
    
    /**
     * Test on single-cell house.
     */
    @Test
    public void testSingleCell() {
        System.out.println("singleCell");
        HouseSpec instance = new HouseSpec(9, new int[] {});
        int expSum = 9;
        int expSize = 1;
        int expDirections = 0;
        int resultSum = instance.getSum();
        int resultSize = instance.getSize();
        int resultDirections = instance.getDirections().length;

        assertEquals(expSum, resultSum, "Sum");
        assertEquals(expSize, resultSize, "Size");
        assertEquals(expDirections, resultDirections, "Directions");
    }

    /**
     * Test on horizontal row of 9 cells.
     */
    @Test
    public void testHorizontalRow() {
        System.out.println("horizontalRow");
        HouseSpec instance = new HouseSpec(45, new int[] {8});
        int expSum = 45;
        int expSize = 9;
        int expDirections = 1;
        int resultSum = instance.getSum();
        int resultSize = instance.getSize();
        int resultDirections = instance.getDirections().length;

        assertEquals(expSum, resultSum, "Sum");
        assertEquals(expSize, resultSize, "Size");
        assertEquals(expDirections, resultDirections, "Directions");
    }

    /**
     * Test on vertical column of 9 cells.
     */
    @Test
    public void testVerticalColumn() {
        System.out.println("verticalColumn");
        HouseSpec instance = new HouseSpec(45, new int[] {0, -8});
        int expSum = 45;
        int expSize = 9;
        int expDirections = 2;
        int resultSum = instance.getSum();
        int resultSize = instance.getSize();
        int resultDirections = instance.getDirections().length;

        assertEquals(expSum, resultSum, "Sum");
        assertEquals(expSize, resultSize, "Size");
        assertEquals(expDirections, resultDirections, "Directions");
    }

    /**
     * Test on a 3x3 square (Nonet).
     */
    @Test
    public void testNonet() {
        System.out.println("nonet");
        HouseSpec instance = new HouseSpec(45, new int[] {2, -1, -2, -1, 2});
        int expSum = 45;
        int expSize = 9;
        int expDirections = 5;
        int resultSum = instance.getSum();
        int resultSize = instance.getSize();
        int resultDirections = instance.getDirections().length;

        assertEquals(expSum, resultSum, "Sum");
        assertEquals(expSize, resultSize, "Size");
        assertEquals(expDirections, resultDirections, "Directions");
    }

    /**
     * Test with scanner.
     */
    @Test
    public void testScanner() {
        System.out.println("scanner");
        Scanner scanner = new Scanner("45 1 8");
        HouseSpec instance = new HouseSpec(scanner);
        int expSum = 45;
        int expSize = 9;
        int expDirections = 1;
        int resultSum = instance.getSum();
        int resultSize = instance.getSize();
        int resultDirections = instance.getDirections().length;

        assertEquals(expSum, resultSum, "Sum");
        assertEquals(expSize, resultSize, "Size");
        assertEquals(expDirections, resultDirections, "Directions");
    }

    /**
     * Test of toString method, of class HouseSpec.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        HouseSpec instance = new HouseSpec(45, new int[] {8});
        String expResult = "45 1 8";
        String result = instance.toString();
        assertEquals(expResult, result, "Result");
    }
}

