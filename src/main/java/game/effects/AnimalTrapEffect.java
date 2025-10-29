package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.statuses.ImmobilizedStatus;
import game.traps.TrapAbilities;

/**
 * AnimalTrapEffect class to represent an AnimalTrapEffect that implements TrapEffect.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public class AnimalTrapEffect implements TrapEffect{

    /**
     * This method first checks if this target is a player.
     * If it isn't a player. It will apply the Immobilized Status to the target
     *
     * @param target the actor that triggered the trap
     * @param location the location of the trap
     * @return A string that shows what happens after it triggered the trap
     */
    public String apply(Actor target, Location location){
        if (!target.hasAbility(Abilities.IS_PLAYER)){
            target.enableAbility(TrapAbilities.IMMOBILIZED);
            target.addStatus(new ImmobilizedStatus());
            return target + " has triggered the animal trap. It successfully immobilized the target.";
        }
        return target + " has triggered the animal trap but it doesn't immobilized the target as it is not an animal.";
    }
}
