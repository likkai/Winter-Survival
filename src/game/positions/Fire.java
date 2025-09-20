/**
 * A package to store all positions
 */
package game.positions;

import game.statuses.BurnStatus;
import game.actionables.Flammable;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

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
    private final static int LIFESPAN = 3;

    /**
     * Constructor for the Fire class
     */
    public Fire() {
        super('^', "Fire");
    }

    /**
     * A method to update the fire every turn
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {

        if (age < LIFESPAN) {
            if (location.containsAnActor()) {
                Flammable flammable = location.getActorAs(Flammable.class);
                if (flammable != null) {
                    location.getActor().addStatus(new BurnStatus(flammable));
                }
            }

        } else {
            location.setGround(new Dirt());
        }
        age++;
    }
}
