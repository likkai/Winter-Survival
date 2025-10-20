package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
/**
 * Class representing an intrinsic weapon called a fangs
 * This intrinsic weapon deals 50 damage points with a 50% chance
 * to hit the target.
 * @author Lim Kian Bong
 */
public class Fangs extends IntrinsicWeapon {
    public Fangs() {
        super(50, "bite", 50, "fangs");
    }
}
