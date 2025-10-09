package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.stateBehaviours.SteelStateBehaviour;

import java.util.Random;

/**
 * <h1>Steel State</h1>
 * TO BE ADDED
 * @author Ethan Yeng
 * @version 1.0.0
 * */

public class SteelState extends State {

    public static int HEALTH_CHANGE = 50;

    public int getHealthChange() {
        return HEALTH_CHANGE;
    }

    public SteelState() {
        super (new SteelStateBehaviour(),50);
    }

    @Override
    public void adoptState(Actor actor) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthChange());
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthChange());
        System.out.println("SteelState adopted");
    }


    public boolean nextState(Actor actor) {
        Random rand = new Random();
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.DECREASE,getHealthChange());
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.DECREASE,getHealthChange());
        return rand.nextInt(getMaxProbability()) < getProbability();
    }
}
