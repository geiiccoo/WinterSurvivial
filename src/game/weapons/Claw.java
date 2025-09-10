package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing a claw attack, the intrinsic weapon of bears.
 */
public class Claw extends IntrinsicWeapon {
    /**
     * Constructs a new Claw weapon with specified damage and accuracy.
     */
    public Claw() {
        super(75, "claws", 80, "claw");
    }
}
