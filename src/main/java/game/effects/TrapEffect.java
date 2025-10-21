package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * TrapEffect interface to represent a trap effect
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public interface TrapEffect {
    /**
     * Method to show that the effect is applied on a target
     * @param target the target to apply the effect on
     * @param location The location where the trap is applied.
     * @return A string that shows that the effect has been applied
     */
    String apply(Actor target, Location location);
}
