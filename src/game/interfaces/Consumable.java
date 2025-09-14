package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Class representing an interface for items that can be consumed by actors.
 */
public interface Consumable {
    /**
     * Defines the effect that occurs when an actor consumes this item.
     *
     * @param actor the Actor consuming this item
     * @return  a String describing what happened when the item was consumed
     */
    String consume(Actor actor);
}
