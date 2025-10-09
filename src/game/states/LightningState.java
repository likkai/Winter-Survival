package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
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

    public LightningState() {
        super (new LightningStateBehaviour(),50);
    }

    @Override
    public void adoptState(Actor actor) {
        System.out.println("LightningState adoptState");
    }

    public boolean nextState(Actor actor) {
        Random rand = new Random();
        return rand.nextInt(getMaxProbability()) < getProbability();
    }
}
