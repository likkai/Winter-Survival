package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

public class FrostbittenStatus implements Status {
    private int duration;
    private final int damage;
    private final static int minDuration = 0;

    public FrostbittenStatus(int duration, int damage) {
        this.duration = duration;
        this.damage = damage;
    }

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

    @Override
    public boolean isStatusActive() {
        return duration > minDuration;
    }
}
