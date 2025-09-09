package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;

import java.util.Random;

/**
 * Class representing an action to sleep for a random duration (6-10 turns).
 * @author Reico Kok Tong Shin
 */
public class SleepAction extends Action {
    /**
     * Random number generator for determining sleep duration
     */
    private static final Random random = new Random();

    /**
     * Number of turns remaining for this sleep action
     */
    private int remainingTurns;

    /**
     * Initial number of turns this sleep action was set to
     */
    private final int initialTurns;

    /**
     * Whether this is the first turn of the sleep action
     */
    private final boolean firstTurn;

    /**
     * Constructor for creating a new SleepAction.
     */
    public SleepAction() {
        this.initialTurns = random.nextInt(5) + 6; // decide ONCE every turn (6–10)
        this.remainingTurns = initialTurns;
        this.firstTurn = true;
    }

    /**
     * Private constructor for creating continuation of an existing SleepAction.
     *
     * @param remainingTurns    Number of turns left to sleep
     * @param initialTurns      Original duration of the sleep action
     */
    private SleepAction(int remainingTurns, int initialTurns) {
        this.remainingTurns = remainingTurns;
        this.initialTurns = initialTurns;
        this.firstTurn = false;
    }

    /**
     * Executes the sleep action for this turn.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return  A string describing what happened during this turn of sleeping
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (firstTurn) {
            actor.enableAbility(Abilities.SLEEPING);

            // consume first turn
            remainingTurns--;
            return actor + " sleeps for " + remainingTurns + " turns.";
        } else {
            if (remainingTurns > 0) {
                remainingTurns--;
                return actor + " is sleeping for " + remainingTurns + " more turns.";
            } else {
                actor.disableAbility(Abilities.SLEEPING);
                return actor + " wakes up.";
            }
        }
    }

    /**
     * Returns the description shown in the action menu.
     *
     * @param actor The actor performing the action.
     * @return  A string describing the action for menu display
     */
    @Override
    public String menuDescription(Actor actor) {
        // always show the fixed preview
        return actor + " sleeps for " + initialTurns + " turns";
    }

    /**
     * Returns the next action in the sleep sequence.
     * @return  The next SleepAction if more sleep turns remain, null otherwise
     */
    @Override
    public Action getNextAction() {
        if (remainingTurns > 0) {
            return new SleepAction(remainingTurns, initialTurns);
        }
        return null;
    }
}
