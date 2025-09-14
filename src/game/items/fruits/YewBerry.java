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
 * Class representing a yew berry that causes the consumer to fall unconscious.
 */
public class YewBerry extends Item implements Consumable {
    /**
     * Constructs a new YewBerry item.
     */
    public YewBerry() {
        super("Yew Berry", 'x', true);
    }

    /**
     * Consumes the yew berry, setting the actor's health to 0 and causing
     * them to fall unconscious.
     *
     * @param actor the Actor consuming this item
     * @return  a String describing the unconsciousness effect
     */
    @Override
    public String consume(Actor actor) {
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, 0);
        return actor + " eats the " + this + " and they fell unconscious.";
    }

    /**
     * Returns the list of actions that can be performed with this yew berry.
     *
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return  an ActionList containing available actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(new ConsumeAction(this, this));
        return actions;
    }
}
