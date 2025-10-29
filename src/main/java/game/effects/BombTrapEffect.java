package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;

public class BombTrapEffect implements TrapEffect{

    private static final int BOMB_RADIUS = 2;

    private static final int BOMB_DAMAGE = 40;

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
