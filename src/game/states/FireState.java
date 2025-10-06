package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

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

    public FireState(Behaviour behaviour) {
        super (behaviour);
    }

    public void adoptState(Actor actor, GameMap gameMap) {

    }

    public State nextState(Actor actor, GameMap gameMap) {
        return null;
    }
}
