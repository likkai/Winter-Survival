package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.stateBehaviours.EarthStateBehaviour;

/**
 * <h1>EarthState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class EarthState extends State {

    public static final int HEALTH_INCREASE = 50;

    public EarthState() {
        super(new EarthStateBehaviour());
    }

    public int getHealthIncrease() {
        return HEALTH_INCREASE;
    }

    @Override
    public void adoptState(Actor actor, GameMap gameMap) {

        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthIncrease());
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthIncrease());
    }

    //Make sure to reduce health back to normal after going next state
    @Override
    public State nextState(Actor actor, GameMap map) {
        return null;
    }
}
