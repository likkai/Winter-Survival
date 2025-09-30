package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

public abstract class State {

    public State(Behaviour behaviour) {
        setBehaviour(behaviour);
    }

    private Behaviour behaviour;
    public Behaviour getBehaviour() {
        return behaviour;
    }

    public void setBehaviour(Behaviour behaviour) {
        this.behaviour = behaviour;
    }
    public abstract void adoptState();

    public abstract State nextState(Actor actor, GameMap map);
}
