package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * <h1>Beaconable</h1>
 * Beaconable interface to represent a beaconable
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public interface Beaconable {

    /**
     * Method to show the beaconable has been used to apply on the beacon for the effect
     * @param actor The actor that owns the beaconable
     * @param map The map the actor is on
     * @return A string saying the beaconable has been used to apply on the beacon for the effect
     */
    String beaconBy(Actor actor, GameMap map);
}
