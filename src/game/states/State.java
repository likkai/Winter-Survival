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

    /**
     * Adopt the current state and change the actor behaviour and attributes if applicable, and also
     * change the map if applicable
     * @param actor The actor that have this state
     * @param gameMap The map the actor is on
     */
    public abstract void adoptState(Actor actor, GameMap gameMap);

    /**
     * Allow the actor to change to next state
     * @param actor The actor that have this state
     * @param map The map the actor is on
     * @return The next state
     */
    public abstract State nextState(Actor actor, GameMap map);
}
