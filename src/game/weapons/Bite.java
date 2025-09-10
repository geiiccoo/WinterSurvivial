package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing a bite attack, the intrinsic weapon of wolves.
 */
public class Bite extends IntrinsicWeapon {
    /**
     * Constructs a new Bite weapon with specified damage and accuracy.
     */
    public Bite() {
        super(50,"bites",50,"bite");
    }
}
