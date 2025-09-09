package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing the Player.
 * @author Adrian Kristanto
 * Modified by:
 * @author Reico Kok Tong Shin
 */
public class Player extends Actor {
    /**
     * Current hydration level
     */
    private int hydration;

    /**
     * Current warmth level
     */
    private int warmth;

    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.setIntrinsicWeapon(new BareFist());

        this.hydration = 20;
        this.warmth = 30;
    }

    /**
     * Decreases the player's hydration and warmth level each turn.
     * If player has DRINKING ability, hydration +4 and removes the ability.
     * Otherwise, hydration and warmth -1.
     */
    private void decreaseLevels() {
        if (this.hasAbility(Abilities.DRINKING)) {
            hydration += 4;
            this.disableAbility(Abilities.DRINKING);
        }

        hydration--;
        warmth--;
    }

    /**
     * Determines if the player is conscious.
     *
     * @return  true if the player is conscious, false otherwise
     */
    @Override
    public boolean isConscious() {
        return super.isConscious()
                && hydration >= 0
                && warmth >= 0;
    }

    /**
     * Handles the player becoming unconscious and determines the cause.
     * Removes the player from the game map and returns a message describing why player became unconscious.
     *
     * @param map where the actor fell unconscious
     * @return  A string describing why the player became unconscious
     */
    @Override
    public String unconscious(GameMap map) {
        String reason;
        if (this.getAttribute(BaseAttributes.HEALTH) <= 0) {
            reason = "injuries";
        } else if (hydration < 0) {
            reason = "dehydration";
        } else if (warmth < 0) {
            reason = "freezing";
        } else {
            reason = "unknown causes";
        }

        map.removeActor(this);
        return "The Explorer has become unconscious due to " + reason;
    }

    /**
     * Displays the player's current statistics including health, hydration, and warmth.
     *
     * @param display   The display object used to show the statistics to the user
     */
    private void displayStatistics(Display display) {
        display.println(name + " ("+ this.getAttribute(BaseAttributes.HEALTH) + "/" + this.getMaximumAttribute(BaseAttributes.HEALTH) + ")");
        display.println("Hydration: " + hydration);
        display.println("Warmth: " + warmth);
    }

    /**
     * Executes the player's turn in the game.
     * Checks consciousness, handles multi-turn actions, decreases survival levels,
     * displays statistics, and presents available actions to the player.
     *
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return  The action chosen by the player for this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (!isConscious()) {
            display.println(unconscious(map));
            return new DoNothingAction();
        }

        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        decreaseLevels();
        displayStatistics(display);

        Location currentLocation = map.locationOf(this);
        if (currentLocation != null) {
            for (Item item : currentLocation.getItems()) {
                actions.add(item.allowableActions(this, currentLocation));
            }
        }

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }
}