package game.states;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * <h1>EarthState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class EarthState implements Behaviour,State {


    @Override
    public Action generateAction(Actor actor, GameMap map) {
        return null;
    }

    @Override
    public void adoptState() {

    }

    @Override
    public State nextState(Actor actor, GameMap map) {
        return null;
    }
}
