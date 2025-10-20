package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * <h1>Drinkable</h1>
 * Drinkable interface to represent a drinkable.
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public interface Drinkable {

    /**
     *Method to show that the drinkable is drunk by an actor
     * @param actor the actor that owns the drinkable
     * @return A string that shows that the drinkable has been drunk
     */
    String drunkBy(Actor actor);

    /**
     * Method to check if the drinkable can be drunk
     * For example, Bottle has a limit number of sips
     *
     * @return true by default
     */
    default boolean canDrink() {
        return true;
    }
}
