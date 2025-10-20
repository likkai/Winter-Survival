package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * <h1>Sleepable</h1>
 * Sleepable interface to represent a Sleepable.
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public interface Sleepable {

    /**
     * Method to show that the sleepable is slept by the actor
     * @param actor the actor that owns the sleepable
     * @return A string that shows that the sleepable has been slept by the actor
     */
    String sleptBy(Actor actor);

}
