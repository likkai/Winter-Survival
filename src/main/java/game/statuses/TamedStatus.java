package game.statuses;

import edu.monash.fit2099.engine.capabilities.Status;

/**
 * <h1>TamedStatus</h1>
 * Tamed Status class to represent TamedStatus
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class TamedStatus implements Status {

    /**
     * Method to show this status is active or not
     * @return True , which means this status is active
     */
    @Override
    public boolean isStatusActive() {
        return true;
    }
}
