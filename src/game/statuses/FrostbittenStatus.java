package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.animals.AnimalAttributes;
import game.players.PlayerAttributes;

public class FrostbittenStatus implements Status {
    private int duration;
    private final static int minDuration = 0;

    public FrostbittenStatus(int duration) {
        this.duration = duration;
    }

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

    @Override
    public boolean isStatusActive() {
        return duration > minDuration;
    }
}
