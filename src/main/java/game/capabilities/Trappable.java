package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Trappable interface to represent a Trappable.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public interface Trappable {
    /**
     *Method to show that the actor is trapped by a trappable
     * @param actor the target getting trapped
     * @param location the location of the trap
     * @return A string that shows that the actor has been trapped
     */
    String trapped(Actor actor, Location location);
}
