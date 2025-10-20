package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * <h1>Steel Dragon Attack Action / Hibernate Action</h1>
 *
 * Effects of Dragon entering steel form
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class HibernateAction extends Action {

    /**
     * number of turns left
     */
    private int turnsLeft;

    /**
     * a set value to determine how much is healed per turn
     */
    private static final int healPerTurn = 25;

    /**
     * Constructor for Hibernate Action
     * @param turnsLeft to determine how many turns this action will run
     */
    public HibernateAction(int turnsLeft) {
        this.turnsLeft = turnsLeft;
    }

    /**
     * Method to enter steel state hibernation
     * @param actor The actor performing the action.
     * @param gameMap The map the actor is on.
     * @return A string showing the actor has attacked around it
     */
    @Override
    public String execute (Actor actor, GameMap gameMap) {
        actor.heal(healPerTurn);
        turnsLeft--;
        return actor + " hibernates and recovers " + healPerTurn + " health";
    }

    /**
     * Gives a signal to continue or stop this action
     * @return this action or stop action
     */
    @Override
    public Action getNextAction() {
        if (turnsLeft > 0) {
            return this;
        } else {
            return null;
        }
    }

    /**
     * A string to be printed back in the menu
     * @param actor The actor performing the action.
     * @return returns a string to be shown in menu
     */
    @Override
    public String menuDescription (Actor actor) {
        return actor + " enters hibernation (steel state)";
    }

    /**
     * Tracker method to return number of turns the dragon remains in hibernation
     * @return returns number of turns left for this action
     */
    public boolean tracker() {
        return turnsLeft <= 0;
    }

}
