package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.CommonAttributes;


/**
 * A class representing FrostbittenStatus
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class FrostbittenStatus implements Status {

    /**
     * The remaining duration that the frost lasts for
     */
    private int duration;

    /**
     * The minimum duration that this status can reduce to
     */
    private final static int minDuration = 0;

    /**
     * The amount of warmth level to decrease each tick
     */
    private final static int WARMTH_DECREASE_AMOUNT = 1;

    /**
     * Constructor for the FrostbittenStatus class
     * @param duration the remaining duration that the frost lasts for
     */
    public FrostbittenStatus(int duration) {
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
            if (!actor.hasAbility(Abilities.COLD_RESISTANT))
                actor.modifyAttribute(CommonAttributes.WARMTH_LEVEL, ActorAttributeOperation.DECREASE, WARMTH_DECREASE_AMOUNT);
            duration--;
        }
    }

    /**
     * Indicates whether the target is still frostbitten.
     *
     * @return true if the remaining duration is greater than 0, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return duration > minDuration;
    }
}