package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.stateBehaviours.IceStateBehaviour;

import java.util.Random;

/**
 * <h1>IceState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class IceState extends State {

    private static final int PROBABILITY = 50;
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
