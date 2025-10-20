package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import game.states.stateBehaviours.LightningStateBehaviour;

import java.util.Random;

/**
 * <h1>Lightning State</h1>
 *
 * Dragon entering lightning state will hit 3 times randomly.
 *
 *
 * @author Ethan Yeng
 * @version 1.0.0
 * */

public class LightningState extends State{

    /**
     * Constructor for the LightningState class
     */
    public LightningState() {
        super (new LightningStateBehaviour(),50);
    }

    /**
     * Method to adopt the Lightning State
     * @param actor The actor that have this state
     */
    @Override
    public void adoptState(Actor actor) {
        System.out.printf(actor + " enters Lightning State %n");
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
