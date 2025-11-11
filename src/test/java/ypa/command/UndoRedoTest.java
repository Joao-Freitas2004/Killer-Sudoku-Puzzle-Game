/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt 
 * to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java 
 * to edit this template
 */ 

package ypa.command;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test file that tests each public function in UndoRedo.java to ensure TDD. 
 * Also ensuring that it has been implemented according to specification.
 * @author jazman 1923072
 * @author Arhan 1940198
 */
public class UndoRedoTest {
    
    /**
     * Maintains an instance of UndoRedo and two Command objects.
     */
    private UndoRedo undoRedo;
    private Command command1;
    private Command command2;
    
    /**
     * Method used to set up the testing environment before each test case.
     * It initializes an instance of UndoRedo and two instances of 
     * GenericCommand named "Command1" and "Command2".
     * The @SuppressWarnings annotation is used to suppress 
     * raw types and unchecked warnings associated with the use of generics.
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    @BeforeEach
    public void setUp() {
        undoRedo = new UndoRedo();
        command1 = new GenericCommand("Command1");
        command2 = new GenericCommand("Command2");
    }

    @Test
    public void testCanUndoRedo() {
        assertFalse(undoRedo.canUndo());
        assertFalse(undoRedo.canRedo());

        undoRedo.did(command1);
        assertTrue(undoRedo.canUndo());
        assertFalse(undoRedo.canRedo());

        undoRedo.undo(true);
        assertFalse(undoRedo.canUndo());
        assertTrue(undoRedo.canRedo());

        undoRedo.redo();
        assertTrue(undoRedo.canUndo());
        assertFalse(undoRedo.canRedo());
    }

    @Test
    public void testLastDoneUndone() {
        undoRedo.did(command1);
        assertEquals(command1, undoRedo.lastDone());

        undoRedo.undo(true);
        assertEquals(command1, undoRedo.lastUndone());
    }

    @Test
    public void testClear() {
        undoRedo.did(command1);
        undoRedo.did(command2);
        undoRedo.clear();

        assertFalse(undoRedo.canUndo());
        assertFalse(undoRedo.canRedo());
    }

    @Test
    public void testUndoAll() {
        undoRedo.did(command1);
        undoRedo.did(command2);
        undoRedo.undoAll(true);

        assertFalse(undoRedo.canUndo());
        assertTrue(undoRedo.canRedo());
    }

    @Test
    public void testRedoAll() {
        undoRedo.did(command1);
        undoRedo.did(command2);
        undoRedo.undoAll(true);
        undoRedo.redoAll();

        assertTrue(undoRedo.canUndo());
        assertFalse(undoRedo.canRedo());
    }

    @Test
    public void testLastDoneThrowsExceptionWhenNoCommandsToUndo() {
        assertThrows(IllegalStateException.class, () -> undoRedo.lastDone());
    }

    @Test
    public void testLastUndoneThrowsExceptionWhenNoCommandsToRedo() {
        assertThrows(IllegalStateException.class, () -> undoRedo.lastUndone());
    }

    @Test
    public void testUndoThrowsExceptionWhenNoCommandsToUndo() {
        assertThrows(IllegalStateException.class, () -> undoRedo.undo(true));
    }

    @Test
    public void testRedoThrowsExceptionWhenNoCommandsToRedo() {
        assertThrows(IllegalStateException.class, () -> undoRedo.redo());
    }

}
