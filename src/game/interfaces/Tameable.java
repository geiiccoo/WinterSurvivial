package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

/**
 * Class representing interface for actors that can be tamed by other actors.
 */
public interface Tameable {
    /**
     * Attempts to tame this actor using the provided food item.
     *
     * @param tamer the Actor attempting to tame this tameable
     * @param food  the Item being used as food for taming
     * @return      a String describing the result of the taming attempt
     */
    String tame(Actor tamer, Item food);

    /**
     * Checks if this actor is currently tamed.
     *
     * @return  true if this actor has been tamed, false otherwise
     */
    boolean isTamed();

    /**
     * Gets the owner of this tamed actor.
     *
     * @return  the Actor who owns this tameable, or null if not tamed
     */
    Actor getOwner();
}
