package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.traps.TrapAbilities;

/**
 * A class representing ImmobilizedStatus
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class ImmobilizedStatus implements Status {

    /**
     * The duration that will happen for immobilize
     */
    private static final int IMMOBILIZE_DURATION = 5;

    /**
     * The remaining duration that the immobilize lasts for
     */
    private int duration;

    /**
     * The minimum duration that this status can reduce to
     */
    private final static int minDuration = 0;

    /**
     * Constructor for the ImmobilizedStatus class
     */
    public ImmobilizedStatus() {
        this.setDuration(IMMOBILIZE_DURATION);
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
            actor.enableAbility(TrapAbilities.IMMOBILIZED);
            duration--;
            if(duration <= 0){
                actor.disableAbility(TrapAbilities.IMMOBILIZED);
            }
        }
    }

    /**
     * A getter for duration
     * @return the amount of duration
     */
    public int getDuration(){
        return duration;
    }

    /**
     * A setter for duration
     */
    public void setDuration(int duration){
        this.duration = duration;
    }

    /**
     * A getter for minDuration
     * @return the amount of minDuration
     */
    public int getMinDuration(){
        return minDuration;
    }

    /**
     * Indicates whether the target is still immobilized.
     *
     * @return true if the remaining duration is greater than 0, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.getDuration() > this.getMinDuration();
    }
}
