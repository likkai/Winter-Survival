package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.animals.AnimalAttributes;
import game.players.PlayerAttributes;


/**
 * A class representing FrostbittenStatus
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class FrostbittenStatus implements Status {

    /**
     * The duration that will happen for frostbitten
     */
    private static final int FROST_DURATION = 3;

    /**
     * The remaining duration that the frost lasts for
     */
    private int duration;

    /**
     * The minimum duration that this status can reduce to
     */
    private final static int minDuration = 0;

    /**
     * Constructor for the FrostbittenStatus class
     */
    public FrostbittenStatus() {
        this.setDuration(FROST_DURATION);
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
            if (!actor.hasAbility(Abilities.COLD_RESISTANT)){
                if(actor.hasStatistic(AnimalAttributes.WARMTH_LEVEL)){
                    actor.modifyAttribute(AnimalAttributes.WARMTH_LEVEL, ActorAttributeOperation.DECREASE, 1);
                } else if (actor.hasStatistic(PlayerAttributes.WARMTH_LEVEL)){
                    actor.modifyAttribute(PlayerAttributes.WARMTH_LEVEL, ActorAttributeOperation.DECREASE, 1);
                }
            }
            duration--;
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
     * Indicates whether the target is still frostbitten.
     *
     * @return true if the remaining duration is greater than 0, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.getDuration() > this.getMinDuration();
    }
}