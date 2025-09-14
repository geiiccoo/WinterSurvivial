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

/**
 * Class representing a behavior that makes an actor collect consumable items and deliver them
 * to their owner. The actor will search for consumable items in the area, pick them up,
 * and deliver them to the owner when adjacent.
 */
public class CollectFruitBehaviour implements Behaviour {
    /**
     * The owner who receives collected fruits
     */
    private final Actor owner;

    /**
     * Constructs a new CollectFruitBehaviour.
     *
     * @param owner The owner who receives collected fruits
     */
    public CollectFruitBehaviour(Actor owner) {
        this.owner = owner;
    }

    /**
     * Generates an action to collect or deliver fruits based on current state.
     * If the actor has fruit and is adjacent to the owner, delivers the fruit.
     * Otherwise, searches for and attempts to collect consumable items from
     * the current location or adjacent locations.
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return  a GiveFruitAction, PickUpAction, or MoveAction, or null if no fruits available
     */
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

    /**
     * Searches for and attempts to collect consumable items from the current
     * location or adjacent locations. Prioritizes items in the current location
     * before searching adjacent areas.
     *
     * @param actor the Actor collecting the fruit
     * @param actorLocation the current Location of the actor
     * @return  a PickUpAction or MoveAction to collect fruit, or null if no fruits found
     */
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

    /**
     * Checks if the actor currently has any consumable items in their inventory.
     *
     * @param actor the Actor to check
     * @return  true if the actor has at least one consumable item, false otherwise
     */
    private boolean hasFruit(Actor actor) {
        for (Item item : actor.getItemInventory()) {
            if (item.asCapability(Consumable.class).isPresent()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if two locations are adjacent (Manhattan distance of 1).
     *
     * @param a the first Location
     * @param b the second Location
     * @return  true if the locations are adjacent, false otherwise
     */
    private boolean isAdjacent(Location a, Location b) {
        int distance = Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
        return distance == 1;
    }
}
