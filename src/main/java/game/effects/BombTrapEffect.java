package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;

/**
 * BombTrapEffect class to represent a BombTrapEffect that implements TrapEffect.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public class BombTrapEffect implements TrapEffect{

    /**
     * The radius that the bomb will deal damage to
     */
    private static final int BOMB_RADIUS = 2;

    /**
     * The damage that the bomb deals
     */
    private static final int BOMB_DAMAGE = 40;

    /**
     * This method gets the target that has stepped on the trap, and checks if there is any other
     * victim that is within the radius, if any.
     * Deals the same amount of damage, which is 40, to the target and victims.
     *
     * @param target the actor that triggered the trap
     * @param location the location of the trap
     * @return A string that shows what happens after it triggered the trap
     */
    public String apply(Actor target, Location location){
        if (target != null){
            List<Location> nearbyLocations = location.getNearbyLocations(BOMB_RADIUS);
            List<Location> bombTargets = new ArrayList<>(nearbyLocations);
            bombTargets.add(location);
            int count = 0;
            for (Location nearby : bombTargets){
                if(nearby.containsAnActor()){
                    Actor bombTarget = nearby.getActor();
                    bombTarget.hurt(BOMB_DAMAGE);
                    count++;
                }
            }
            return target + " has triggered the bomb trap. " + count + " actor is also affected";
        }
        return "Invalid target";
    }
}
