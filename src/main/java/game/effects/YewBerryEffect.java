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
     * The duration of the poison effect
     */
    private static final int POISON_DURATION = 5;

    /**
     * The damage dealt for poison
     */
    private static final int POISON_DAMAGE = 4;

    /**
     * Method to show that the snow effect is applied on a target
     * @param target the target to apply the effect on
     * @return A string that shows that the effect has been applied
     */
    @Override
    public String apply(Actor target) {
        target.addStatus(new PoisonStatus(POISON_DURATION, POISON_DAMAGE));
        return " It also successfully poison the target.";
    }
}