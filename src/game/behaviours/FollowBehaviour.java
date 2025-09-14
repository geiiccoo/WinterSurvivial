package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing a behavior that makes an actor follow a target actor by moving closer to them.
 * The follower will attempt to stay within 1 tile of the target by moving
 * to locations that reduce the Manhattan distance between them.
 */
public class FollowBehaviour implements Behaviour {
    /**
     * The actor being followed
     */
    private final Actor target;

    /**
     * Constructs a new FollowBehaviour.
     *
     * @param target    the Actor to be followed
     */
    public FollowBehaviour(Actor target) {
        this.target = target;
    }

    /**
     * Generates a movement action to follow the target actor.
     * If the actor is already adjacent to the target (distance <= 1),
     * no action is needed. Otherwise, attempts to move to a location
     * that reduces the distance to the target.
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return  a MoveActorAction toward the target, or null if already close or no valid moves
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if (!map.contains(target) || !map.contains(actor)) {
            return null;
        }

        Location here = map.locationOf(actor);
        Location there = map.locationOf(target);

        int currentDistance = distance(here, there);

        if (currentDistance <= 1) {
            return null;
        }

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                int newDistance = distance(destination, there);
                if (newDistance < currentDistance) {
                    return new MoveActorAction(destination, exit.getName());
                }
            }
        }

        return null;
    }

    /**
     * Calculates the Manhattan distance between two locations.
     *
     * @param a the first Location
     * @param b the second Location
     * @return  the Manhattan distance between the two locations
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }
}
