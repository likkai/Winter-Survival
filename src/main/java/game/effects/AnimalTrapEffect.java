package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.statuses.ImmobilizedStatus;

public class AnimalTrapEffect implements TrapEffect{
    public String apply(Actor target, Location location){
        if (!target.hasAbility(Abilities.IS_PLAYER)){
            target.addStatus(new ImmobilizedStatus());
            return "It successfully immobilized the target.";
        }
        return "It doesn't immobilized the target as it is not an animal.";
    }
}
