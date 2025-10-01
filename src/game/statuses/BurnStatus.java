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
 * @author Ben Chong Wei Heng
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class BurnStatus implements Status {

    /**
     * The amount of damage dealt in one burn tick
     */
    private final int burnDamage;

    /**
     * The remaining duration that the burn lasts for
     */
    private int duration;

    /**
     * The minimum duration that this burn status can reduce to
     */
    private final static int minDuration = 0;

    /**
     * Constructor for the BurnStatus class
     * @param burnDamage the amount of damage dealt in one burn tick
     * @param duration the remaining duration that the burn lasts for
     */
    public BurnStatus(int burnDamage, int duration) {
        this.burnDamage = burnDamage;
        this.duration = duration;
    }

    /**
     * Called once per tick to update the status of the game entity.
     *
     * @param gameEntity the entity this status is attached to
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {

        if (location.containsAnActor()) {
            Actor actor = location.getActor();
            actor.hurt(burnDamage);
            duration--;

            if(!actor.isConscious()){
                actor.unconscious(location.map());
                duration = minDuration;
            }
        }
    }

    /**
     * Indicates whether the flammable is still burning.
     *
     * @return true if remaining burn duration is greater than 0, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return duration > minDuration;
    }

}
