package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface State {

    void adoptState();

    State nextState(Actor actor, GameMap map);
}
