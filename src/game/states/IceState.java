package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.stateBehaviours.IceStateBehaviour;

/**
 * <h1>IceState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class IceState extends State {

    public IceState() {
        super(new IceStateBehaviour());
    }

    @Override
    public void adoptState(Actor actor, GameMap gameMap) {
    }

    @Override
    public State nextState(Actor actor, GameMap map) {
        return null;
    }
}
