package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.stateBehaviours.WindStateBehaviour;

/**
 * <h1>WindState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class WindState extends State{

    public WindState() {
        super(new WindStateBehaviour());
    }

    @Override
    public void adoptState(Actor actor) {

    }

    @Override
    public State nextState(Actor actor, GameMap map) {
        return null;
    }
}
