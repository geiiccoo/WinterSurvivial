package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DrinkAction;

public class Bottle extends Item {
    private int uses;
    private static final int MAX_USES = 10;

    public Bottle() {
        super("Bottle", 'o', true);
        this.uses = MAX_USES;
    }

    public boolean isEmpty() {
        return uses <= 0;
    }

    public void consume() {
        if (uses > 0) {
            uses--;
        }
    }

    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);
        if (!isEmpty() && location.getActor() == otherActor) {
            actions.add(new DrinkAction(this));
        }
        return actions;
    }
}
