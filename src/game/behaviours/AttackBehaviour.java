package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;

/**
 * Class representing a behavior that makes an actor attack other actors in adjacent locations.
 * The actor will look for targets in all adjacent locations and attack the first suitable target found.
 */
public class AttackBehaviour implements Behaviour {
    /**
     * Generates an attack action if there are suitable targets in adjacent locations.
     * Scans all adjacent locations for actors of different types and returns
     * an AttackAction for the first suitable target found.
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return  an AttackAction, or null if no suitable targets exist
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(actor);

        // Check all adjacent locations for potential targets
        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();

            // Check if there is an actor at this location
            if (destination.containsAnActor()) {
                Actor target = destination.getActor();

                // Don't attack the same type of actors
                if (!target.getClass().equals(actor.getClass())) {
                    return new AttackAction(target, exit.getName());
                }
            }
        }

        return null;
    }
}
