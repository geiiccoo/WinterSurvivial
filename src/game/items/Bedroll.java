package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SleepAction;

public class Bedroll extends Item {
    public Bedroll() {
        super("Bedroll", '=', true);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);
        if (location.getActor() == otherActor) {
            actions.add(new SleepAction());
        }
        return actions;
    }
}
