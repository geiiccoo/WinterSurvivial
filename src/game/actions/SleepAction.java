package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;

import java.util.Random;

public class SleepAction extends Action {
    private static final Random random = new Random();

    private int remainingTurns;
    private final int initialTurns;
    private boolean firstTurn;

    public SleepAction() {
        this.initialTurns = random.nextInt(5) + 6; // decide ONCE (6–10)
        this.remainingTurns = initialTurns;
        this.firstTurn = true;
    }

    private SleepAction(int remainingTurns, int initialTurns) {
        this.remainingTurns = remainingTurns;
        this.initialTurns = initialTurns;
        this.firstTurn = false;
    }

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

    @Override
    public String menuDescription(Actor actor) {
        // always show the fixed preview
        return actor + " sleeps for " + initialTurns + " turns";
    }

    @Override
    public Action getNextAction() {
        if (remainingTurns > 0) {
            return new SleepAction(remainingTurns, initialTurns);
        }
        return null;
    }
}
