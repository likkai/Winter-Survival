package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * <h1>Edible</h1>
 * Edible interface to represent an Edible
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public interface Edible {

    /**
     *Method to show that the edible is eaten by an actor
     * @param actor the actor that owns the edible
     * @return A string that shows that the edible has been eaten
     */
    String ateBy(Actor actor);
}
