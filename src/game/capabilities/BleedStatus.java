package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;

public class BleedStatus implements Status {

    private int duration;
    private final int damage;

    public BleedStatus(int duration, int damage) {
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
                duration =0;
            }
        }
    }

    @Override
    public boolean isStatusActive() {
        return duration > 0;
    }

    @Override
    public String toString() {
        return "Bleedable";
    }
}
