package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

public class SpringTrapEffect implements TrapEffect{
    public String apply(Actor target, Location location){
        return "It successfully bounced the target.";
    }
}
