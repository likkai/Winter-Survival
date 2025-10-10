package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import game.states.stateBehaviours.EarthStateBehaviour;

import java.util.Random;

/**
 * <h1>EarthState</h1>
 * Earth State class which allows actor to gain health for this state only and also create rock
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class EarthState extends State {

    /**
     * Constant that shows the probability of the earth state
     */
    private static final int PROBABILITY = 50;
    /**
     * Constant that shows how much health will be changed when adopting/changing state
     */
    public static final int HEALTH_CHANGE = 50;

    /**
     * Constructor for the EarthState class
     */
    public EarthState() {
        super(new EarthStateBehaviour(), PROBABILITY);
    }

    /**
     * Getter method for health change constant
     * @return health change
     */
    public int getHealthChange() {
        return HEALTH_CHANGE;
    }

    /**
     * Method to adopt the Earth state which increase his health
     * @param actor The actor that have this state
     */
    @Override
    public void adoptState(Actor actor) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, getHealthChange());
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, getHealthChange());
        System.out.println(actor + "adopted earth State");
    }

    /**
     * Method to change state if success , and if success , reduce the health back to normal
     * @param actor The actor that have this state
     * @return Boolean which says if the actor can change state or not
     */
    @Override
    public boolean nextState(Actor actor) {
        Random rand = new Random();
        if (rand.nextInt(getMaxProbability()) < getProbability()) {
            actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.DECREASE, getHealthChange());
            return true;
        }
        return false;
    }
}
