package game.trees;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.fruits.YewBerry;

/**
 * Class representing a yew berry tree that periodically drops yew berry items.
 * Yew berry trees produce yew berries every 5 turns, dropping them in
 * adjacent empty locations.
 */
public class YewBerryTree extends Ground {
    /**
     * Counter to track the number of turns that have passed
     */
    private int turnCounter = 0;

    /**
     * Constructs a new YewBerryTree.
     */
    public YewBerryTree() {
        super('Y', "Yew Berry Tree");
    }

    /**
     * Called each turn to update the tree's state.
     * Every 5 turns, the tree will attempt to drop a yew berry in an
     * adjacent empty location.
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        turnCounter++;
        if (turnCounter % 5 == 0) {
            dropYewBerry(location);
        }
    }

    /**
     * Helper function to drop a yew berry in an adjacent empty location.
     * Searches through all exits from the tree's location and places
     * a yew berry in the first empty location found.
     *
     * @param treeLocation  the Location of this yew berry tree
     */
    private void dropYewBerry(Location treeLocation) {
        for (Exit exit : treeLocation.getExits()) {
            Location neighbour = exit.getDestination();
            if (neighbour.getItems().isEmpty()) {
                neighbour.addItem(new YewBerry());
                break;
            }
        }
    }
}
