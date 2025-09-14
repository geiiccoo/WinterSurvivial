package game.items.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.interfaces.Consumable;
import game.actions.ConsumeAction;

/**
 * Class representing an apple item that can be consumed for health and hydration restoration.
 */
public class Apple extends Item implements Consumable {
    /**
     * Constructs a new Apple item.
     */
    public Apple() {
        super("Apple", 'a', true);
    }

    /**
     * Consumes the apple, restoring 3 health points and enabling the EATING ability.
     * That restores 2 hydration levels to the consuming actor.
     *
     * @param actor the Actor consuming this item
     * @return  a String describing the healing and hydration effects
     */
    @Override
    public String consume(Actor actor) {
        actor.heal(3);
        actor.enableAbility(Abilities.EATING);
        return actor + " eats the " + this + " and restores 3 health and 2 hydration.";
    }

    /**
     * Returns the list of actions that can be performed with this apple.
     *
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return  an ActionList containing available actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(new ConsumeAction(this,this));
        return actions;
    }
}
