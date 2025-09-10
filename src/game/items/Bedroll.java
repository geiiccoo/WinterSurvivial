package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SleepAction;

/**
 * Class representing a Bedroll item.
 * @author Reico Kok Tong Shin
 */
public class Bedroll extends Item {
    /**
     * Constructor for creating a new bedroll
     */
    public Bedroll() {
        super("Bedroll", '=', true);
    }

    /**
     * Returns the list of actions that can be performed with this bedroll.
     *
     * @param location the location of the other actor
     * @return  ActionList containing available actions for this bedroll
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = super.allowableActions(location);
        if (location.containsAnActor()) {
            actions.add(new SleepAction());
        }
        return actions;
    }
}
