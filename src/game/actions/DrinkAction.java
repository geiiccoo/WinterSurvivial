package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.items.Bottle;

/**
 * Class representing an action to drink from a bottle to restore hydration.
 * @author Reico Kok Tong Shin
 */
public class DrinkAction extends Action {
    /**
     * The bottle being consumed from
     */
    private final Bottle bottle;

    /**
     * Constructor for creating a new DrinkAction.
     *
     * @param bottle    The bottle to drink from
     */
    public DrinkAction(Bottle bottle) {
        this.bottle = bottle;
    }

    /**
     * Executes the drinking action.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return  A string describing the result of the drinking attempt
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (bottle.isEmpty()) {
            return actor + " cannot drink from " + bottle + " as it is empty";
        }

        actor.enableAbility(Abilities.DRINKING);
        bottle.consume();

        return actor + " drinks from the " + bottle + " and restores 4 hydration points.";
    }

    /**
     * Returns the description shown in the action menu.
     *
     * @param actor The actor performing the action.
     * @return  A string describing the action for menu display
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes " + bottle;
    }
}
