package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class representing a behavior that makes an actor wander randomly around the game map.
 * The actor will attempt to move to a random adjacent location that it can enter.
 */
public class WanderBehaviour implements Behaviour {
    /**
     * Random number generator for selecting movement directions
     */
    private final Random random = new Random();

    /**
     * Generates a random movement action for the actor.
     * Examines all possible exits from the actor's current location
     * and randomly selects one that the actor can move to.
     *
     * @param actor the Actor enacting the behaviour
     * @param map the map that actor is currently on
     * @return an Action, or null if no MoveAction is possible
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        ArrayList<Action> actions = new ArrayList<>();

        // Reference: edu.monash.fit2099.demo.forest
        for (Exit exit : map.locationOf(actor).getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                actions.add(exit.getDestination().getMoveAction(actor, exit.getName(), exit.getHotKey()));
            }
        }

        if (!actions.isEmpty()) {
            return actions.get(random.nextInt(actions.size()));
        }
        else {
            return null;
        }
    }
}
