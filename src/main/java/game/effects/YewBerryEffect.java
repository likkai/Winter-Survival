package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import game.statuses.PoisonStatus;

/**
 * YewBerryEffect class to represent a YewBerryEffect that implements CoatingEffect.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public class YewBerryEffect implements CoatingEffect{
    /**
     * Method to show that the snow effect is applied on a target
     * @param target the target to apply the effect on
     * @return A string that shows that the effect has been applied
     */
    @Override
    public String apply(Actor target) {
        target.addStatus(new PoisonStatus());
        return " It also successfully poison the target.";
    }
}