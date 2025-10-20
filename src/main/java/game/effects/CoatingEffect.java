package game.effects;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * CoatingEffect interface to represent a coating effect
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public interface CoatingEffect {
    /**
     * Method to show that the effect is applied on a target
     * @param target the target to apply the effect on
     * @return A string that shows that the effect has been applied
     */
    String apply(Actor target);
}