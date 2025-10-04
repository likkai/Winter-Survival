package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * <h1>Steel State</h1>
 * TO BE ADDED
 * @author Ethan Yeng
 * @version 1.0.0
 * */

public class SteelState extends State {

    public static int HEALTH_INCREASE = 50;

    public int getHealthIncrease() {
        return HEALTH_INCREASE;
    }

    public SteelState(Behaviour behaviour) {
        super (behaviour);
    }

    public void adoptState(Actor actor, GameMap gameMap) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthIncrease());
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,getHealthIncrease());
    }

    public State nextState(Actor actor, GameMap gameMap) {
        return null;
    }
}
