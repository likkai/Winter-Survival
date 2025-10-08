package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;


/**
 * A class representing PoisonStatus
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class PoisonStatus implements Status {

    /**
     * The duration that will happen for poison
     */
    private static final int POISON_DURATION = 5;

    /**
     * The damage dealt for poison
     */
    private static final int POISON_DAMAGE = 4;

    /**
     * The remaining duration that the poison lasts for
     */
    private int duration;

    /**
     * The amount of damage dealt in one tick
     */
    private int damage;

    /**
     * The minimum duration that this status can reduce to
     */
    private final static int minDuration = 0;

    /**
     * Constructor for the PoisonStatus class
     */
    public PoisonStatus() {
        this.setDuration(POISON_DURATION);
        this.setDamage(POISON_DAMAGE);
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
            actor.hurt(damage);
            duration--;

            if(!actor.isConscious()){
                actor.unconscious(location.map());
                duration = minDuration;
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
     * A getter for Damage
     * @return the amount of damage dealt in one tick
     */
    public int getDamage(){
        return duration;
    }

    /**
     * A setter for Damage
     */
    public void setDamage(int damage){
        this.damage = damage;
    }

    /**
     * A getter for minDuration
     * @return the amount of minDuration
     */
    public int getMinDuration(){
        return minDuration;
    }

    /**
     * Indicates whether the target is still poisoned.
     *
     * @return true if the remaining duration is greater than 0, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.getDuration() > this.getMinDuration();
    }
}
