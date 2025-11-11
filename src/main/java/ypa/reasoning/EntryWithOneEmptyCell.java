package ypa.reasoning;

import ypa.command.Command;
import ypa.command.CompoundCommand;
import ypa.command.SetCommand;
import ypa.model.AbstractGroup;
import ypa.model.Cell;
import ypa.model.House;
import ypa.model.Puzzle;

/**
 * When all cells but one of an entry have been filled,
 * then the last empty cell remaining can be calculated.
 *
 * @author Tom Verhoeff (Eindhoven University of Technology)
 */
public class EntryWithOneEmptyCell extends EmptyCellReasoner {

    public EntryWithOneEmptyCell(Puzzle puzzle) {
        super(puzzle);
    }

    @Override
    CompoundCommand applyToCell(Cell cell) throws NullPointerException {
        if (!cell.isEmpty()) {
            throw new IllegalArgumentException(this.getClass().getSimpleName()
                    + "applyToCell.pre failed: cell is not empty");
        }
        CompoundCommand result = super.applyToCell(cell);

        for (AbstractGroup g : cell.groups()) {
            if (g instanceof House && g.getStateCount(Cell.EMPTY) == 1) {
                // g is a horizontal or vertical entry with one empty cell
                int sum = ((House) g).getSpecification().getSum();
                int newState = sum - g.getTotal();
                if (!puzzle.isValidNumber(newState)) {
                    return null;
                }
                final Command command = new SetCommand(cell, newState);
                command.execute();
                final boolean valid = puzzle.isValid();
                command.revert();
                if (valid) {
                    result.add(command);
                    return result;
                } else {
                    return null;
                }
            }
        }

        return result;
    }

}
