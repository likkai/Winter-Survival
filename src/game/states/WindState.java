package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.stateBehaviours.WindStateBehaviour;

import java.util.Random;

/**
 * <h1>WindState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class WindState extends State{

    private static final int PROBABILITY = 25;
    public WindState() {
        super(new WindStateBehaviour(), PROBABILITY);
    }

    @Override
    public void adoptState(Actor actor) {
        System.out.println(actor + "adopted wind State");
    }

    @Override
    public boolean nextState(Actor actor) {
        Random rand = new Random();
        return rand.nextInt(getMaxProbability()) < getProbability();
    }
}
