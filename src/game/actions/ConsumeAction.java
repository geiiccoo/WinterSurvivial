package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Consumable;

public class ConsumeAction extends Action {
    private final Consumable consumable;
    private final Item item;

    public ConsumeAction(Item item, Consumable consumable) {
        this.item = item;
        this.consumable = consumable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        String result = consumable.consume(actor);
        actor.removeItemFromInventory(item);
        return result;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes " + item;
    }
}
