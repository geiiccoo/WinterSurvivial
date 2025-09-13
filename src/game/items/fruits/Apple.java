package game.items.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.Consumable;
import game.actions.ConsumeAction;

public class Apple extends Item implements Consumable {
    public Apple() {
        super("Apple", 'a', true);
    }

    @Override
    public String consume(Actor actor) {
        actor.heal(3);
        actor.enableAbility(Abilities.EATING);
        return actor + " eats the " + this + " and restores 3 health and 2 hydration.";
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(new ConsumeAction(this,this));
        return actions;
    }
}
