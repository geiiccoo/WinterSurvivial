package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Consumable;

/**
 * Class representing an action where an actor consumes a consumable item.
 * This action removes the item from the actor's inventory after consumption.
 */
public class ConsumeAction extends Action {
    /**
     * The consumable for this action
     */
    private final Consumable consumable;

    /**
     * The item being consumed
     */
    private final Item item;

    /**
     * Constructor.
     *
     * @param item  the item to be consumed
     * @param consumable    the consumable for this action
     */
    public ConsumeAction(Item item, Consumable consumable) {
        this.item = item;
        this.consumable = consumable;
    }

    /**
     * Executes the consumption action by calling the consumable's consume method
     * and removing the item from the actor's inventory.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return  a String describing the result of consuming the item
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = consumable.consume(actor);
        actor.removeItemFromInventory(item);
        return result;
    }

    /**
     * Returns a description of this action for display in menus.
     *
     * @param actor The actor performing the action.
     * @return  a String describing the consumption action for menu display
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes " + item;
    }
}
