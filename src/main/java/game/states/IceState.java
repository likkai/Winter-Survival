package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import game.states.stateBehaviours.IceStateBehaviour;

import java.util.Random;

/**
 * <h1>IceState</h1>
 * Ice State class which allows actor to do blizzard attack
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class IceState extends State {

    /**
     * Constant that shows the probability of the Ice state
     */
    private static final int PROBABILITY = 70;
    /**
     * Constructor for the IceState class
     */
    public IceState() {
        super(new IceStateBehaviour(),PROBABILITY);
    }

    /**
     * Method to adopt the Ice State
     * @param actor The actor that have this state
     */
    @Override
    public void adoptState(Actor actor) {
        System.out.println(actor + "adopted Ice State");
    }

    /**
     * Method to determine if the actor can change to next state or not
     * @param actor The actor that have this state
     * @return True if random number is smaller than probability
     */
    @Override
    public boolean nextState(Actor actor) {
        Random rand = new Random();
        return rand.nextInt(getMaxProbability()) < getProbability();
    }

}
