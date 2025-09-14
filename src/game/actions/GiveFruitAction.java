package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Class representing an action where an actor gives a fruit item to another actor.
 * This action transfers the item from the giver's inventory to the owner's inventory.
 */
public class GiveFruitAction extends Action {
    /**
     * The actor who will receive the fruit
     */
    private final Actor owner;

    /**
     * The fruit item being given
     */
    private final Item fruit;

    /**
     * Constructs a new GiveFruitAction.
     *
     * @param owner the Actor who will receive the fruit
     * @param fruit the Item being given
     */
    public GiveFruitAction(Actor owner, Item fruit) {
        this.owner = owner;
        this.fruit = fruit;
    }

    /**
     * Executes the fruit giving action by transferring the item from the
     * actor's inventory to the owner's inventory.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return  a String describing the fruit transfer
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        actor.removeItemFromInventory(fruit);
        owner.addItemToInventory(fruit);

        return actor + " gives " + fruit + " to " + owner + ".";
    }

    /**
     * Returns a description of this action for display in menus.
     *
     * @param actor The actor performing the action.
     * @return  a String describing the fruit giving action for menu display
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " gives " + fruit + " to " + owner;
    }
}
