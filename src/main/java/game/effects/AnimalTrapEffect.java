package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.statuses.ImmobilizedStatus;
import game.traps.TrapAbilities;

public class AnimalTrapEffect implements TrapEffect{
    public String apply(Actor target, Location location){
        if (!target.hasAbility(Abilities.IS_PLAYER)){
            target.enableAbility(TrapAbilities.IMMOBILIZED);
            target.addStatus(new ImmobilizedStatus());
            return target + " has triggered the animal trap. It successfully immobilized the target.";
        }
        return target + " has triggered the animal trap but it doesn't immobilized the target as it is not an animal.";
    }
}
