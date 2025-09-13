package game.actors;


import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.behaviours.AttackBehaviour;
import game.behaviours.WanderBehaviour;
import game.actions.AttackAction;
import game.weapons.Claw;

import java.util.Map;
import java.util.TreeMap;

/**
 * Class representing a Bear actor in the game.
 * Bears will attack other actors and wander around the map when no targets are available.
 */
public class Bear extends Actor {
    /**
     * Map of behaviors with their priorities, lower numbers have higher priority
     * Reference: edu.monash.fit2099.demo.forest
     */
    private Map<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * Constructs a new Bear with default attributes.
     */
    public Bear() {
        super("Bear", 'B', 200);
        this.setIntrinsicWeapon(new Claw());
        this.enableAbility(Abilities.CAN_ATTACK);
        this.behaviours.put(0, new AttackBehaviour());
        this.behaviours.put(999, new WanderBehaviour());
    }

    /**
     * Determines the action to take on this turn by evaluating behaviors in priority order.
     * Behaviors with lower priority numbers are evaluated first.
     * Reference: edu.monash.fit2099.demo.forest
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do interesting things in
     *                   conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return  the Action to be performed this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.generateAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

    /**
     * Returns the list of actions that other actors can perform on this Bear.
     * Allows other actors with the CAN_ATTACK ability to attack this bear.
     *
     * @param otherActor the Actor that might be performing attack
     * @param direction String representing the direction of the other Actor
     * @param map current GameMap
     * @return  an ActionList containing available actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        if (otherActor.hasAbility(Abilities.CAN_ATTACK)) {
            actions.add(new AttackAction(this, direction));
        }
        return actions;
    }
}
