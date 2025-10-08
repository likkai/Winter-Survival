package game.coatings;

import edu.monash.fit2099.engine.actors.Actor;
import game.statuses.PoisonStatus;

public class YewBerryEffect implements CoatingEffect{
    @Override
    public String apply(Actor target) {
        target.addStatus(new PoisonStatus(5, 4));
        return " It also successfully poison the target.";
    }
}
