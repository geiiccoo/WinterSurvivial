package game.interfaces;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;

public interface Tameable {
    String tame(Actor tamer, Item food);

    boolean isTamed();

    Actor getOwner();
}
