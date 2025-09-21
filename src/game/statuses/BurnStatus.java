/**
 * A package to store all statuses
 */
package game.statuses;

import edu.monash.fit2099.engine.actors.Actor;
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
     * The amount of damage dealt in one burn tick
     */
    private final static int BURN_DAMAGE = 5;

    /**
     * The remaining duration that the burn lasts for
     */
    private int duration = 5;

    /**
     * Constructor for the BurnStatus class
     */
    public BurnStatus() {}

    /**
     * Called once per tick to update the status of the game entity.
     *
     * @param gameEntity the entity this status is attached to
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        Actor actor = location.getActor();
        if (actor != null) {
            actor.hurt(BURN_DAMAGE);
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
