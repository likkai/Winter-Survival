package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import game.statuses.FrostbittenStatus;

/**
 * SnowEffect class to represent a SnowEffect that implements CoatingEffect.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public class SnowEffect implements CoatingEffect{
    /**
     * Method to show that the snow effect is applied on a target
     * @param target the target to apply the effect on
     * @return A string that shows that the effect has been applied
     */
    @Override
    public String apply(Actor target) {
        target.addStatus(new FrostbittenStatus());
        return " It also successfully frostbitten the target.";
    }
}