package ypa.gui;
import java.awt.Color;
import ypa.model.House;
import java.util.Map;
import java.util.HashMap;

/**
 * This class implements static methods for coloring cages in Killer Sudoku.
 * We use a greedy graph coloring algorithm.
 * 
 * @author Jekabs Gritans
 */
public class CageColoring {

    /**
     * These are all the available colors for coloring cages.
     */
    private static Color[] colors = {
        Color.GREEN, Color.BLUE, Color.ORANGE, Color.CYAN, Color.MAGENTA, Color.PINK, Color.LIGHT_GRAY, Color.DARK_GRAY,
        Color.GREEN.darker(), Color.BLUE.darker(), Color.ORANGE.darker(), Color.CYAN.darker(), Color.MAGENTA.darker(), Color.PINK.darker()
    };

    //TODO: Implement greedy graph coloring

    /**
     * Colors the cages in the given list of cages.
     * @param cages the list of cages to color
     * @return a map from cages to colors
     */
    public static Map<House, Color> colorCages(Iterable<House> cages) {
        Map<House, Color> cageColors = new HashMap<>();
        int colorIndex = 0;
        for (House cage : cages) {
            if (colorIndex >= colors.length) {
                colorIndex = 0;
            }
            cageColors.put(cage, colors[colorIndex]);
            colorIndex++;
        }
        return cageColors;
    }
    

}
