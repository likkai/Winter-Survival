package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.states.stateBehaviours.SteelStateBehaviour;

import java.util.Random;

/**
 * <h1>Steel State</h1>
 *
 * Steel State makes dragon enter hibernation and heals rapidly each turn
 *
 * @author Ethan Yeng
 * @version 1.0.0
 * */

public class SteelState extends State {

    /**
     * Constant that shows how much health will be changed when adopting/changing state
     */
    public static int HEALTH_CHANGE = 50;

    /**
     * Getter method for health change constant
     * @return health change
     */
    public int getHealthChange() {
        return HEALTH_CHANGE;
    }

    /**
     * Constructor for the SteelState class
     */
    public SteelState() {
        super (new SteelStateBehaviour(),50);
    }

    /**
     * Method to adopt the Steel State
     * @param actor The actor that have this state
     */
    @Override
    public void adoptState(Actor actor) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthChange());
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthChange());
        System.out.println("SteelState adopted");
    }

    /**
     * Method to determine if the actor can change to next state or not
     * @param actor The actor that have this state
     * @return True if random number is smaller than probability
     */
    public boolean nextState(Actor actor) {
        Random rand = new Random();
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.DECREASE,getHealthChange());
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.DECREASE,getHealthChange());
        return rand.nextInt(getMaxProbability()) < getProbability();
    }
}
