package game.statuses;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.capabilities.Status;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;

/**
 * <h1>DamageBuffStatus</h1>
 * DamageBuffStatus class to represent a damage buff status
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class DamageBuffStatus implements Status {

    /**
     * The counter of the status
     */
    private int counter;
    /**
     * The total buff duration
     */
    private static final int BUFF_DURATION= 2;

    /**
     * Indicates whether this status is still active.
     * @return true if counter is lower than buff duration,false otherwise
     */
    @Override
    public boolean isStatusActive() {
        return this.getCounter() < getBuffDuration();
    }

    /**
     * Method to get buff duration
     * @return buff duration
     */
    public static int getBuffDuration() {
        return BUFF_DURATION;
    }

    /**
     * Method to get the counter
     * @return counter
     */
    public int getCounter() {
        return counter;
    }

    /**
     * Method to set the counter
     * @param counter the new counter
     */
    public void setCounter(int counter) {
        this.counter = counter;
    }

    /**
     * Method to enable Damage buffed ability if counter is less than buff duration
     * @param currEntity the entity this status is attached to
     * @param location The location of the entity
     */
    public void tickStatus(GameEntity currEntity, Location location) {
        if (getCounter() < getBuffDuration()) {
            currEntity.enableAbility(Abilities.DAMAGE_BUFFED);
            setCounter(getCounter() + 1);
        }
        if (getCounter() == getBuffDuration()) {
            currEntity.disableAbility(Abilities.DAMAGE_BUFFED);

        }
    }
}
