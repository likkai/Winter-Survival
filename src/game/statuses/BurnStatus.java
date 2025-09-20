/**
 * A package to store all statuses
 */
package game.statuses;

import game.actionables.Flammable;
import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A class representing BurnStatus
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class BurnStatus implements Status {

    /**
     * The remaining duration that the burn lasts for
     */
    private int duration = 5;

    /**
     * The flammable that is burning
     */
    private final Flammable flammable;

    /**
     * Constructor for the BurnStatus class
     * @param flammable the flammable that is burning
     */
    public BurnStatus(Flammable flammable) {
        this.flammable = flammable;
    }

    /**
     * Called once per tick to update the status of the burning flammable.
     *
     * @param gameEntity the entity this status is attached to
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        if (flammable != null) {
            flammable.burn(5);
            duration--;
        }
    }

    /**
     * Indicates whether the flammable is still burning.
     *
     * @return true if remaining burn duration is greater than 0, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

}
