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
    private int burnDamage;

    /**
     * The remaining duration that the burn lasts for
     */
    private int duration;

    /**
     * The minimum duration that this burn status can reduce to
     */
    private final static int minDuration = 0;

    /**
     * The number of duration that will decrease per turn
     */
    private final static int AGE_DECREMENT = 1;

    /**
     * Constructor for the BurnStatus class
     * @param burnDamage the amount of damage dealt in one burn tick
     * @param duration the remaining duration that the burn lasts for
     */
    public BurnStatus(int burnDamage, int duration) {
        this.setBurnDamage(burnDamage);
        this.setDuration(duration);
    }

    /**
     * A getter for burnDamage
     * @return the amount of damage dealt in one burn tick
     */
    public int getBurnDamage() {
        return burnDamage;
    }

    /**
     * A setter for burnDamage
     * @param burnDamage the amount of damage dealt in one burn tick
     */
    public void setBurnDamage(int burnDamage) {
        this.burnDamage = burnDamage;
    }

    /**
     * A getter for the duration
     * @return the remaining duration that the burn lasts for
     */
    public int getDuration() {
        return this.duration;
    }

    /**
     * A setter for the duration
     * @param duration the remaining duration that the burn lasts for
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * A method to decrease the duration based on the decrement
     * @param decrement the number of duration that is decreased
     */
    public void decrementDuration(int decrement){
        this.setDuration(this.getDuration() - decrement);
    }

    /**
     * A getter for the MIN_DURATION
     * @return the minimum duration that this burn status can reduce to
     */
    public int getMinDuration() {
        return minDuration;
    }

    /**
     * A getter for the AGE_DECREMENT
     * @return the number of duration that will decrease per turn
     */
    public int getAgeDecrement() {
        return AGE_DECREMENT;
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
            actor.hurt(this.getBurnDamage());
            this.decrementDuration(this.getAgeDecrement());

            if(!actor.isConscious()){
                actor.unconscious(location.map());
                this.setDuration(this.getMinDuration());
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
        return this.getDuration() > this.getMinDuration();
    }

}
