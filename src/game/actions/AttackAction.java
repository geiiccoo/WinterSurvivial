package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;

/**
 * Class representing an attack action that can be performed by an actor against a target.
 * This action uses the actor's intrinsic weapon to attack the specified target and
 * handles the consequences if the target becomes unconscious.
 * Reference: edu.monash.fit2099.demo.forest
 */
public class AttackAction extends Action {
    /**
     * The target actor to be attacked
     */
    private Actor target;

    /**
     * The direction of incoming attack
     */
    private String direction;

    /**
     * Constructor.
     *
     * @param target    the Actor to be attacked
     * @param direction the direction from which the attack should be performed
     */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
    }

    /**
     * Executes the attack action using the actor's intrinsic weapon.
     * If the target becomes unconscious as a result of the attack,
     * the unconscious method is called on the target.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return  a String describing the result of the attack
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Weapon weapon = actor.getIntrinsicWeapon();

        String result = weapon.attack(actor, target, map);

        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    /**
     * Returns a description of this action for display in menus.
     *
     * @param actor The actor performing the action.
     * @return  a String describing the action for menu display
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + target + " at " + direction + " with " + actor.getIntrinsicWeapon();
    }
}
