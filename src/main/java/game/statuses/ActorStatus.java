package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.CommonAttributes;
import game.players.PlayerAttributes;

/**
 * Status that every actor has.
 * Hydration and warmth level decreases by 1 each round (if capable).
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class ActorStatus implements Status {

    /**
     * The amount of hydration level to decrease each tick
     */
    private static final int HYDRATION_DECREASE_AMOUNT = 1;

    /**
     * The amount of warmth level to decrease each tick
     */
    private static final int WARMTH_DECREASE_AMOUNT = 1;

    /**
     * Called once per tick to update the status of the game entity.
     *
     * @param gameEntity the entity this status is attached to
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        Actor actor = location.getActor();

        // Decrease hydration by 1 each turn if the actor is a player
        if (actor.hasAbility(Abilities.IS_PLAYER))
            actor.modifyAttribute(PlayerAttributes.HYDRATION_LEVEL, ActorAttributeOperation.DECREASE, HYDRATION_DECREASE_AMOUNT);

        // Decrease warmth by 1 each turn if the actor is not cold resistant
        if (!actor.hasAbility(Abilities.COLD_RESISTANT))
            actor.modifyAttribute(CommonAttributes.WARMTH_LEVEL, ActorAttributeOperation.DECREASE, WARMTH_DECREASE_AMOUNT);
    }

    /**
     * Indicates whether this status is still active.
     *
     * @return true if active, false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return true;
    }
}
