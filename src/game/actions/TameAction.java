package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Tameable;

public class TameAction extends Action {
    private final Tameable animal;
    private final Item fruit;
    private final String direction;

    public TameAction(Tameable animal, Item fruit, String direction) {
        this.animal = animal;
        this.fruit = fruit;
        this.direction = direction;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.removeItemFromInventory(fruit);
        return animal.tame(actor, fruit);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " tames " + animal + " with " + fruit + " at " + direction;
    }
}
