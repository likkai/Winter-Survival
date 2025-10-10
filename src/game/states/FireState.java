package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import game.states.stateBehaviours.FireStateBehaviour;

import java.util.Random;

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

    /**
     * Constructor for the FireState class
     */
    public FireState() {
        super (new FireStateBehaviour(),50);
    }

    /**
     * Method to adopt the Fire State
     * @param actor The actor that have this state
     */
    @Override
    public void adoptState(Actor actor) {
        System.out.printf(actor + " enters Fire State %n");
    }

    /**
     * Method to determine if the actor can change to next state or not
     * @param actor The actor that have this state
     * @return True if random number is smaller than probability
     */
    public boolean nextState(Actor actor) {
        Random rand = new Random();
        return rand.nextInt(getMaxProbability()) < getProbability();
    }
}
