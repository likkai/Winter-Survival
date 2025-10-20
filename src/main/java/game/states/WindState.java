package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import game.states.stateBehaviours.WindStateBehaviour;

import java.util.Random;

/**
 * <h1>WindState</h1>
 * Wind state class which allows actor to move to a random place in the map with the power of wind
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class WindState extends State{

    /**
     * Constant that shows the probability of the Wind state
     */
    private static final int PROBABILITY = 60;
    /**
     * Constructor for the WindState class
     */
    public WindState() {
        super(new WindStateBehaviour(), PROBABILITY);
    }

    /**
     * Method to adopt the Wind State
     * @param actor The actor that have this state
     */
    @Override
    public void adoptState(Actor actor) {
        System.out.println(actor + "adopted wind State");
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
