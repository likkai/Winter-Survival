package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;

public abstract class State {

    public State(Behaviour behaviour,int probability) {
        setBehaviour(behaviour);
        setProbability(probability);
    }

    public static final int MAX_PROBABILITY = 100;
    private int probability;
    private Behaviour behaviour;
    public Behaviour getBehaviour() {
        return behaviour;
    }

    public int getProbability() {
        return probability;
    }

    public int getMaxProbability() {
        return MAX_PROBABILITY;
    }
    public void setProbability(int probability) {
        this.probability = probability;
    }
    public void setBehaviour(Behaviour behaviour) {
        this.behaviour = behaviour;
    }

    /**
     * Adopt the current state and change the actor behaviour and attributes if applicable, and also
     * change the map if applicable
     * @param actor The actor that have this state
     */
    public abstract void adoptState(Actor actor);

    /**
     * Allow the actor to change to next state
     * @param actor The actor that have this state
     * @return The next state
     */
    public abstract boolean nextState(Actor actor);
}
