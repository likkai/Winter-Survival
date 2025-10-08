package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.stateBehaviours.FireStateBehaviour;

/**
 * <h1>Fire State</h1>
 *
 * Dragon entering fire state will hit all tiles directly adjacent to it.
 * Has a 30% of applying burn effect.
 *
 * @author Ethan Yeng
 * @version 1.0.0
 * */

public class FireState extends State {

    public FireState() {
        super (new FireStateBehaviour());
    }

    public void adoptState(Actor actor) {

    }

    public State nextState(Actor actor, GameMap gameMap) {
        return null;
    }
}
