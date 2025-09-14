package game.actors;


import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.actions.TameAction;
import game.behaviours.*;
import game.actions.AttackAction;
import game.interfaces.Consumable;
import game.interfaces.Tameable;
import game.weapons.Claw;

import java.util.Map;
import java.util.TreeMap;

/**
 * Class representing a Bear actor in the game.
 * Bears will attack other actors and wander around the map when no targets are available.
 */
public class Bear extends Actor implements Tameable {
    /**
     * Map of behaviors with their priorities, lower numbers have higher priority
     * Reference: edu.monash.fit2099.demo.forest
     */
    private Map<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * The actor who has tamed this bear, null if wild
     */
    private Actor owner;

    /**
     * Constructs a new Bear with default attributes.
     */
    public Bear() {
        super("Bear", 'B', 200);
        this.setIntrinsicWeapon(new Claw());
        this.enableAbility(Abilities.CAN_ATTACK);
        this.enableAbility(Abilities.HOSTILE_TO_PLAYER);
        this.behaviours.put(0, new AttackBehaviour());
        this.behaviours.put(1, new WanderBehaviour());
        this.owner = null;
    }

    /**
     * Updates the bear's behavior priorities based on its tamed status.
     * Tamed bear prioritize defending owner, following their owner, then collecting fruits.
     * Wild bear only wander around the map and attack other animals.
     */
    private void updateBehaviours() {
        if (this.isTamed() && this.owner != null) {
            this.behaviours.put(0, new DefendBehaviour(this.owner));
            this.behaviours.put(1, new FollowBehaviour(this.owner));
            this.behaviours.put(2, new CollectFruitBehaviour(this.owner));
            this.behaviours.put(3, new WanderBehaviour());
        } else {
            this.behaviours.clear();
            this.behaviours.put(0, new AttackBehaviour());
            this.behaviours.put(1, new WanderBehaviour());
        }
    }

    /**
     * Helper function to check if an item is consumable.
     *
     * @param item  the Item to check
     * @return      true if the item implements the Consumable interface, false otherwise
     */
    private boolean isConsumable(Item item) {
        return item.asCapability(Consumable.class).isPresent();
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
        updateBehaviours();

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
            if (!this.isTamed() || !otherActor.equals(this.getOwner())) {
                actions.add(new AttackAction(this, direction));
            }
        }

        for (Item item : otherActor.getItemInventory()) {
            if (isConsumable(item)) {
                actions.add(new TameAction(this, item, direction));
            }
        }

        return actions;
    }

    /**
     * Attempts to tame this bear using the provided food item.
     *
     * @param tamer the Actor attempting to tame this tameable
     * @param fruit  the Item being used as food for taming
     * @return      a String describing the result of the taming attempt
     */
    @Override
    public String tame(Actor tamer, Item fruit) {
        if (!this.isTamed()) {
            this.owner = tamer;
            this.disableAbility(Abilities.HOSTILE_TO_PLAYER);
            return tamer + " tames " + this + " with " + fruit + ".";
        } else {
            return this + " is already tamed by " + this.getOwner() + ".";
        }
    }

    /**
     * Checks if this bear is currently tamed.
     *
     * @return  true if this bear has an owner, false if it's wild
     */
    @Override
    public boolean isTamed() {
        return owner != null;
    }

    /**
     * Gets the owner of this tamed bear.
     *
     * @return  the Actor who owns this bear, or null if it's wild
     */
    @Override
    public Actor getOwner() {
        return owner;
    }
}
