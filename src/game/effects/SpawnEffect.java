package game.effects;

import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface specifying the effects that will occur when the animal is spawned.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public interface SpawnEffect {

    /**
     * Method to be called when the animal is spawned.
     * Do nothing by default.
     *
     * @param location The location where the animal is spawned.
     */
    default void onSpawn(Location location) {}
}
