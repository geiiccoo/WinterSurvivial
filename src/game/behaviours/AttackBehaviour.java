package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;

public class AttackBehaviour implements Behaviour {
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
