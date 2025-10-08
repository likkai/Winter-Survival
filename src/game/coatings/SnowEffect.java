package game.coatings;

import edu.monash.fit2099.engine.actors.Actor;
import game.statuses.FrostbittenStatus;
import game.statuses.PoisonStatus;

public class SnowEffect implements CoatingEffect{
    @Override
    public String apply(Actor target) {
        target.addStatus(new FrostbittenStatus(3));
        return " It also successfully frostbitten the target.";
    }
}
