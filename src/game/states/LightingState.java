package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * <h1>Lightning State</h1>
 *
 * Dragon entering lightning state will hit 3 times randomly.
 *
 *
 * @author Ethan Yeng
 * @version 1.0.0
 * */

public class LightingState extends State{

    public LightingState(Behaviour behaviour) {
        super (behaviour);
    }

    public void adoptState(Actor actor, GameMap gameMap) {

    }

    public State nextState(Actor actor, GameMap gameMap) {
        return null;
    }
}
