package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

public class GiveFruitAction extends Action {
    private final Actor owner;
    private final Item fruit;

    public GiveFruitAction(Actor owner, Item fruit) {
        this.owner = owner;
        this.fruit = fruit;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.removeItemFromInventory(fruit);
        owner.addItemToInventory(fruit);

        return actor + " gives " + fruit + " to " + owner + ".";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " gives " + fruit + " to " + owner;
    }
}
