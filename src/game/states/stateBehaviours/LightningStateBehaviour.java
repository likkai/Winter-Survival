package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ThunderAction;

/**
 * <h1>LightningStateBehaviour</h1>
 * Lightning Behaviour class to represent a behaviour where dragon attacks up to 3 times in quick succession.
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class LightningStateBehaviour implements Behaviour {

    /**
     * Return move actor action which allows actor to move to a random location in the map with the power of wind
     * @param actor the Actor acting
     * @param gameMap the GameMap containing the Actor
     * @return move actor action
     */
    @Override
    public Action generateAction (Actor actor, GameMap gameMap) {
        return new ThunderAction();
    }

}
