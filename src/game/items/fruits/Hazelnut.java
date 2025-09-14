package game.items.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.interfaces.Consumable;
import game.actions.ConsumeAction;

/**
 * Class representing a hazelnut item that permanently increases an actor's maximum health.
 */
public class Hazelnut extends Item implements Consumable {
    /**
     * Constructs a new Hazelnut item.
     */
    public Hazelnut() {
        super("Hazelnut", 'n', true);
    }

    /**
     * Consumes the hazelnut, permanently increasing maximum health by 1 point
     * and restoring 1 health point.
     *
     * @param actor the Actor consuming this item
     * @return  a String describing the permanent health increase effect
     */
    @Override
    public String consume(Actor actor) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, 1);
        actor.heal(1);
        return actor + " eats the " + this + " and increases their maximum health by 1.";
    }

    /**
     * Returns the list of actions that can be performed with this hazelnut.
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
