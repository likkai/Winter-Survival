package game.beacons;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;

public class DamageBuffStatus implements Status {

    private int counter;
    private static final int BUFF_DURATION= 2;
    @Override
    public boolean isStatusActive() {
        return false;
    }

    public static int getBuffDuration() {
        return BUFF_DURATION;
    }

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public void tickStatus(GameEntity currEntity, Location location) {
        if (getCounter() < getBuffDuration()) {
            currEntity.enableAbility(Abilities.DAMAGE_BUFFED);
            setCounter(getCounter() + 1);
        }
        else {
            currEntity.disableAbility(Abilities.DAMAGE_BUFFED);
        }
    }
}
