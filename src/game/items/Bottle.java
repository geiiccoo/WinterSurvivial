package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DrinkAction;

/**
 * Class representing a Bottle item.
 * @author Reico Kok Tong Shin
 */
public class Bottle extends Item {
    /**
     * Current number of uses remaining in the bottle
     */
    private int uses;
    /**
     * Max number of uses for a new bottle
     */
    private static final int MAX_USES = 5;

    /**
     * Constructor for creating a new Bottle.
     */
    public Bottle() {
        super("Bottle", 'o', true);
        this.uses = MAX_USES;
    }

    /**
     * Checks if the bottle is empty (no uses remaining).
     *
     * @return  true if the bottle has no uses left, false otherwise
     */
    public boolean isEmpty() {
        return uses <= 0;
    }

    /**
     * Consumes one use from the bottle.
     * Decreases the uses count by 1 if there are uses remaining.
     */
    public void consume() {
        if (uses > 0) {
            uses--;
        }
    }

    /**
     * Returns the list of actions that can be performed with this bottle.
     *
     * @param otherActor the other actor
     * @param location the location of the other actor
     * @return  ActionList containing available actions for this bottle
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);
        if (!isEmpty() && location.getActor() == otherActor) {
            actions.add(new DrinkAction(this));
        }
        return actions;
    }
}
