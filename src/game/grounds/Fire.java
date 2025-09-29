/**
 * A package to store all positions
 */
package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.BurnStatus;

/**
 * A class representing Fire
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class Fire extends Ground {

    /**
     * The duration that the fire has lasted
     */
    private int age = 0;

    /**
     * The maximum duration that a fire can last
     */
    private final int lifeSpan;

    /**
     * Constructor for the Fire class
     * @param lifeSpan the maximum duration that a fire can last
     */
    public Fire(int lifeSpan) {
        super('^', "Fire");
        this.lifeSpan = lifeSpan;
    }

    /**
     * A method to update the fire every turn
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {

        if (age < lifeSpan) {
            if (location.containsAnActor()) {
                location.getActor().addStatus(new BurnStatus(5,5));
            }

        } else {
            location.setGround(new Dirt());
        }
        age++;
    }
}
