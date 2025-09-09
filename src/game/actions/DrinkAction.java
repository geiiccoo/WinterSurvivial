package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.items.Bottle;

public class DrinkAction extends Action {
    private Bottle bottle;

    public DrinkAction(Bottle bottle) {
        this.bottle = bottle;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if (bottle.isEmpty()) {
            return actor + " cannot drink from " + bottle + " as it is empty";
        }

        actor.enableAbility(Abilities.DRINKING);
        bottle.consume();

        return actor + " drinks from the " + bottle + " and restores 4 hydration points.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " consumes " + bottle;
    }
}
