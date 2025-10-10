package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;

/**
 * <h1>Abstract State Class</h1>
 *
 * State Class to represent states to be adopted by dragons
 *
 *
 * @author Ethan Yeng
 * @version 1.0.0
 * */

public abstract class State {

    /**
     * Abstract constructor for States of Dragon
     *
     * @param behaviour     The corresponding behaviour to be called
     * @param probability   Probability of going into next state
     */
    public State(Behaviour behaviour,int probability) {
        setBehaviour(behaviour);
        setProbability(probability);
    }

    /**
     * Preset Max Probability to limit probability stat
     */
    public static final int MAX_PROBABILITY = 100;

    /**
     * The probability limiting chances of going to next state
     */
    private int probability;

    /**
     * The current behaviour linked to the state
     */
    private Behaviour behaviour;

    /**
     * Gets behaviour linked to current state
     * @return  Returns behaviour linked to state
     */
    public Behaviour getBehaviour() {
        return behaviour;
    }

    /**
     * Gets current probability of this state going into next state
     * @return  Returns probability of going into next state
     */
    public int getProbability() {
        return probability;
    }

    /**
     * Gets maximum probability set beforehand for going into next state which is 100
     * @return  Returns maximum probability of going into next state
     */
    public int getMaxProbability() {
        return MAX_PROBABILITY;
    }

    /**
     * Sets probability of going into next state from current state
     * @param probability Probability of going into next state
     */
    public void setProbability(int probability) {
        this.probability = probability;
    }

    /**
     * Sets behaviour to the current state
     * @param behaviour The corresponding behaviour to be called
     */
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
