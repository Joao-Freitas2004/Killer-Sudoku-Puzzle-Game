package ypa.reasoning;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ypa.command.CompoundCommand;
import ypa.model.Cell;
import ypa.model.Puzzle;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test cases for {@link EntryWithOneEmptyCell}.
 *
 * @author wstomv
 */
public class EntryWithOneEmptyCellTest {

    private Puzzle puzzle;

    /**
     * Prepares each test case.
     */
    @BeforeEach
    public void setUp() {
        puzzle = new Puzzle(new Scanner(ReasonerTest.PUZZLE), "Test");
        System.out.println(puzzle);
        System.out.println(puzzle.gridAsString());
    }

    /**
     * Test of applyToCell method, of class EntryWithOneEmptyCell.
     */
    @Test
    public void testApplyToCell() {
        System.out.println("applyToCell");
        Cell cell11 = puzzle.getCell(1, 1);
        cell11.setState(1);
        Cell cell12 = puzzle.getCell(1, 2);
        EntryWithOneEmptyCell instance = new EntryWithOneEmptyCell(puzzle);
        System.out.println(puzzle.gridAsString());
        CompoundCommand result = instance.applyToCell(cell12);
        System.out.println(puzzle.gridAsString());
        assertAll(
                () -> assertEquals(1, result.size(), "result.size()"),
                () -> assertFalse(result.isExecuted(), "result.executed"),
                () -> assertEquals(1, cell11.getState(), "cell 1, 1 state"),
                () -> assertEquals(Cell.EMPTY, cell12.getState(), "cell 1, 2 state"));
    }

    /**
     * Test of apply method, of class EntryWithOneEmptyCell.
     */
    @Test
    public void testApply() {
        System.out.println("apply");
        Cell cell11 = puzzle.getCell(1, 1);
        cell11.setState(1);
        Cell cell12 = puzzle.getCell(1, 2);
        EntryWithOneEmptyCell instance = new EntryWithOneEmptyCell(puzzle);
        System.out.println(puzzle.gridAsString());
        CompoundCommand result = instance.apply();
        System.out.println(puzzle.gridAsString());
        assertAll(
                () -> assertEquals(1, result.size(), "result.size()"),
                () -> assertTrue(result.isExecuted(), "result.executed"),
                () -> assertEquals(1, cell11.getState(), "cell 1, 1 state"),
                () -> assertEquals(2, cell12.getState(), "new cell 1, 2 state"));
    }

}
