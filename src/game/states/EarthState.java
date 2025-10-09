package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.states.stateBehaviours.EarthStateBehaviour;

import java.util.Random;

/**
 * <h1>EarthState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class EarthState extends State {

    private static final int PROBABILITY = 50;
    public static final int HEALTH_CHANGE = 50;

    public EarthState() {
        super(new EarthStateBehaviour(), PROBABILITY);
    }

    public int getHealthChange() {
        return HEALTH_CHANGE;
    }

    @Override
    public void adoptState(Actor actor) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, getHealthChange());
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, getHealthChange());
        System.out.println(actor + "adopted earth State");
    }

    //Make sure to reduce health back to normal after going next state
    @Override
    public boolean nextState(Actor actor) {
        Random rand = new Random();
        if (rand.nextInt(getMaxProbability()) < getProbability()) {
            actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.DECREASE, getHealthChange());
            actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.DECREASE, getHealthChange());
            return true;
        }
        return false;
    }
}
