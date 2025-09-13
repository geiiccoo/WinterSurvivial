package game.trees;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.fruits.Apple;

/**
 * Class representing an apple tree that periodically drops apple items.
 * Apple trees produce apples every 3 turns, dropping them in adjacent
 * empty locations for actors to collect.
 */
public class AppleTree extends Ground {
    /**
     * Counter to track the number of turns that have passed
     */
    private int turnCounter = 0;

    /**
     * Constructs a new AppleTree.
     */
    public AppleTree() {
        super('T', "Apple Tree");
    }

    /**
     * Called each turn to update the tree's state.
     * Every 3 turns, the tree will attempt to drop an apple in an
     * adjacent empty location.
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        turnCounter++;
        if (turnCounter % 3 == 0) {
            dropApple(location);
        }
    }

    /**
     * Helper function to drop an apple in an adjacent empty location.
     * Searches through all exits from the tree's location and places
     * an apple in the first empty location found.
     *
     * @param treeLocation  the Location of this apple tree
     */
    private void dropApple(Location treeLocation) {
        for (Exit exit : treeLocation.getExits()) {
            Location neighbour = exit.getDestination();
            if (neighbour.getItems().isEmpty()) {
                neighbour.addItem(new Apple());
                break;
            }
        }
    }
}
