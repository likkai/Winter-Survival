package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.HibernateAction;

/**
 * <h1>SteelStateBehaviour</h1>
 * Steel Behaviour class to represent a behaviour where dragon enters hibernation, rapidly healing each turn.
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */
public class SteelStateBehaviour implements Behaviour {

    /**
     * Tracks number of turns left for healing
     */
    private final int turnsLeft;

    /**
     * Tracks if there is ongoing action
     */
    private HibernateAction ongoingAction;

    /**
     * Constructor for Steel State behaviour
     * @param turnsLeft number of turns this action will continue for
     */
    public SteelStateBehaviour(int turnsLeft) {
        this.turnsLeft = turnsLeft;
    }

    /**
     * Return move actor action which allows actor to move to a random location in the map with the power of wind
     * @param actor the Actor acting
     * @param gameMap the GameMap containing the Actor
     * @return move actor action
     */
    @Override
    public Action generateAction (Actor actor, GameMap gameMap) {
        if (ongoingAction == null || ongoingAction.tracker()) {
            ongoingAction = new HibernateAction(turnsLeft);
        }
        return ongoingAction;
    }

}
