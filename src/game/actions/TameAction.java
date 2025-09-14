package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Tameable;

/**
 * Class representing an action where an actor attempts to tame a tameable animal.
 */
public class TameAction extends Action {
    /**
     * The tameable animal
     */
    private final Tameable animal;

    /**
     * The consumable item being used as food
     */
    private final Item fruit;

    /**
     * The direction from which the taming attempt is being made
     */
    private final String direction;

    /**
     * Constructs a new TameAction.
     *
     * @param animal    the Tameable animal to be tamed
     * @param fruit     the Item to be used as food
     * @param direction the direction from which the taming attempt is being made
     */
    public TameAction(Tameable animal, Item fruit, String direction) {
        this.animal = animal;
        this.fruit = fruit;
        this.direction = direction;
    }

    /**
     * Executes the taming action by removing the food item from the actor's
     * inventory and attempting to tame the target.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return  a String describing the result of the taming attempt
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.removeItemFromInventory(fruit);
        return animal.tame(actor, fruit);
    }

    /**
     * Returns a description of this action for display in menus.
     *
     * @param actor The actor performing the action.
     * @return  a String describing the taming action for menu display
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " tames " + animal + " with " + fruit + " at " + direction;
    }
}
