package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import game.states.stateBehaviours.IceStateBehaviour;

import java.util.Random;

/**
 * <h1>IceState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class IceState extends State {

    private static final int PROBABILITY = 70;
    public IceState() {
        super(new IceStateBehaviour(),PROBABILITY);
    }

    @Override
    public void adoptState(Actor actor) {
        System.out.println(actor + "adopted Ice State");
    }

    @Override
    public boolean nextState(Actor actor) {
        Random rand = new Random();
        return rand.nextInt(getMaxProbability()) < getProbability();
    }

}
