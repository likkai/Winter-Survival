/**
 * A package that stores all actionable
 */
package game.actionables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Interface representing a teleportable
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public interface Teleportable {

    /**
     * A method to show the actor teleporting using the teleportable
     * @param actor the actor using this teleportable
     * @param map the map that the actor is in
     * @param destination the destination of the teleportation
     * @return a string that shows the actor teleporting using the teleportable
     */
    String teleportedBy(Actor actor, GameMap map, Location destination);

    /**
     * A method to generate the outcome of the teleport attempt
     * defaulted to always succeed
     * @return a boolean representing if the teleportation was a success or a failure, true if success, false if failure
     */
    default boolean generateTeleportOutcome(){
        return true;
    }
}
