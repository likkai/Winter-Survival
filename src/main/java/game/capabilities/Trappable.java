package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
/**
 * <h1>Tameable</h1>
 * Tameable interface to represent a Tameable
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public interface Trappable {

    /**
     * Method to show that the tameable is tamed by the actor
     * @param actor the actor that is trying to tame the tameable
     * @return A string that shows that the actor has tamed the tameable
     */
    String trapped(Actor actor, Item item);
}
