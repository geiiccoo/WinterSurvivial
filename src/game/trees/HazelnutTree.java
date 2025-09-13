package game.trees;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.fruits.Hazelnut;

/**
 * Class representing a hazelnut tree that periodically drops hazelnut items.
 * Hazelnut trees produce hazelnuts every 10 turns, dropping them in
 * adjacent empty locations for actors to collect.
 */
public class HazelnutTree extends Ground {
    /**
     * Counter to track the number of turns that have passed
     */
    private int turnCounter = 0;

    /**
     * Constructs a new HazelnutTree.
     */
    public HazelnutTree() {
        super('A', "Hazelnut Tree");
    }

    /**
     * Called each turn to update the tree's state.
     * Every 10 turns, the tree will attempt to drop a hazelnut in an
     * adjacent empty location.
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        turnCounter++;
        if (turnCounter % 10 == 0) {
            dropHazelnut(location);
        }
    }

    /**
     * Helper function to drop a hazelnut in an adjacent empty location.
     * Searches through all exits from the tree's location and places
     * a hazelnut in the first empty location found.
     *
     * @param treeLocation  the Location of this hazelnut tree
     */
    private void dropHazelnut(Location treeLocation) {
        for (Exit exit : treeLocation.getExits()) {
            Location neighbour = exit.getDestination();
            if (neighbour.getItems().isEmpty()) {
                neighbour.addItem(new Hazelnut());
                break;
            }
        }
    }
}
