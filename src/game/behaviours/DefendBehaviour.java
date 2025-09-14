package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.actions.AttackAction;

public class DefendBehaviour implements Behaviour {
    private final Actor owner;

    public DefendBehaviour(Actor owner) {
        this.owner = owner;
    }

    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(owner);

        // Scan all exits (adjacent tiles) around the owner
        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor target = destination.getActor();

                // Check if target has the HOSTILE_TO_PLAYER ability
                if (target.hasAbility(Abilities.HOSTILE_TO_PLAYER)) {
                    return new AttackAction(target, exit.getName());
                }
            }
        }
        return null;
    }
}
