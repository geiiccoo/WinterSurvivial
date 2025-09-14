package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.GiveFruitAction;
import game.interfaces.Consumable;

public class CollectFruitBehaviour implements Behaviour {
    private final Actor owner;

    public CollectFruitBehaviour(Actor owner) {
        this.owner = owner;
    }

    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if (!map.contains(owner) || !map.contains(actor)) {
            return null;
        }

        Location actorLocation = map.locationOf(actor);
        Location ownerLocation = map.locationOf(owner);

        // If it has fruit, give them
        if (hasFruit(actor)) {
            if (isAdjacent(actorLocation, ownerLocation)) {
                // Adjacent to owner - give fruit immediately
                for (Item item : actor.getItemInventory()) {
                    if (item.asCapability(Consumable.class).isPresent()) {
                        return new GiveFruitAction(owner, item);
                    }
                }
            } else {
                return null;
            }
        }
        return findAndCollectFruit(actor, actorLocation);
    }

    private Action findAndCollectFruit(Actor actor, Location actorLocation) {
        // Check current location for fruits
        for (Item item : actorLocation.getItems()) {
            if (item.asCapability(Consumable.class).isPresent() && item.getPickUpAction(actor) != null) {
                return item.getPickUpAction(actor);
            }
        }

        // Check adjacent locations for fruits
        for (Exit exit : actorLocation.getExits()) {
            Location destination = exit.getDestination();
            for (Item item : destination.getItems()) {
                if (item.asCapability(Consumable.class).isPresent() && destination.canActorEnter(actor)) {
                    return destination.getMoveAction(actor, "to collect fruit", exit.getHotKey());
                }
            }
        }

        return null;
    }

    private boolean hasFruit(Actor actor) {
        for (Item item : actor.getItemInventory()) {
            if (item.asCapability(Consumable.class).isPresent()) {
                return true;
            }
        }
        return false;
    }

    private boolean isAdjacent(Location loc1, Location loc2) {
        int distance = Math.abs(loc1.x() - loc2.x()) + Math.abs(loc1.y() - loc2.y());
        return distance == 1;
    }
}
