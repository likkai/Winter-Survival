package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Sleepable;

import java.util.Random;

/**
 * <h1>SleepAction</h1>
 * SleepAction class to represent a SleepAction done by a camper.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class SleepAction extends Action {

    /**
     * A sleepable object
     */
    private Sleepable sleepable;
    /**
     * How many turns will be skipped when you use this action
     */
    private int sleepTime;
    /**
     * Constant which represents the maximum turns that the action can skip
     */
    private static final int MAXIMUM_TIME = 10;
    /**
     * Constant which represents the Minimum turns that the action can skip
     */
    private static final int MINIMUM_TIME = 6;

    /**
     * A constructor for the SleepAction class
     * @param sleepable Sleepable object
     */
    public SleepAction(Sleepable sleepable) {
        setSleepable(sleepable);
        Random random = new Random();
        int randomTime = random.nextInt(MAXIMUM_TIME - MINIMUM_TIME+1) + MINIMUM_TIME;
        setSleepTime(randomTime);
    }

    /**
     * Getter method for sleepable attribute
     * @return sleepable object
     */
    private Sleepable getSleepable() {
        return sleepable;
    }

    /**
     * Setter method for sleepable attribute
     * @param sleepable sleepable object
     */
    private void setSleepable(Sleepable sleepable) {
        this.sleepable = sleepable;
    }

    /**
     * Method to sleep in the sleepable for the actor
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing that the sleep action has been executed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        sleepTime--;
        return getSleepable().sleptBy(actor);
    }

    /**
     * Method to provide description of the sleep action
     * @param actor The actor performing the action.
     * @return A string showing that the actor can sleep in this sleepable for how many turns in menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " will sleep in this " + getSleepable().getClass().getSimpleName() +
                " for " + getSleepTime() + " turns.";
    }

    /**
     * Getter method for sleeptime attribute
     * @return sleeptime
     */
    private int getSleepTime() {
        return sleepTime;
    }

    /**
     * Setter method for sleeptime attribute
     * @param sleepTime the new sleeptime
     */
    private void setSleepTime(int sleepTime) {
        this.sleepTime = sleepTime;
    }

    /**
     * Method to get the nextAction
     * @return this action if the sleepTime is still greater than 0, else null
     */
    @Override
    public Action getNextAction() {
        if (sleepTime > 0) {
            return this;
        }
        return null;
    }
}
