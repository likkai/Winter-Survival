package game.coatings;

import edu.monash.fit2099.engine.actors.Actor;
import game.statuses.FrostbittenStatus;

public class SnowEffect implements CoatingEffect{
    @Override
    public String apply(Actor target) {
        target.addStatus(new FrostbittenStatus());
        return " It also successfully frostbitten the target.";
    }
}
