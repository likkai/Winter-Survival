package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.players.PlayerAttributes;

public class PlayerStatus implements Status {

    /**
     * Called once per tick to update the status of the game entity.
     *
     * @param gameEntity the entity this status is attached to
     * @param location the location of the entity
     */
    @Override
    public void tickStatus(GameEntity gameEntity, Location location) {
        Actor actor = location.getActor();

        //Decrease warmth level and hydration level by 1
        actor.modifyAttribute(PlayerAttributes.HYDRATION_LEVEL, ActorAttributeOperation.DECREASE, 1);
        actor.modifyAttribute(PlayerAttributes.WARMTH_LEVEL, ActorAttributeOperation.DECREASE, 1);

        // Check whether the player is dead
        for (PlayerAttributes attributes : PlayerAttributes.values()) {
            if (actor.getAttribute(attributes) == 0) {
                actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, 0);
            }
        }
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
