package game.states;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * <h1>EarthState</h1>
 * TO BE ADDED
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class EarthState extends State {

    public static final int HEALTH_INCREASE = 50;

    public EarthState(Behaviour behaviour) {
        super(behaviour);
    }

    @Override
    public void adoptState(Actor actor, GameMap gameMap) {

        actor.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,50);
        actor.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE,50);
    }

    @Override
    public State nextState(Actor actor, GameMap map) {
        return null;
    }
}
