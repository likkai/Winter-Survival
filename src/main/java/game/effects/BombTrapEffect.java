package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

public class BombTrapEffect implements TrapEffect{

    private static final int BOMB_RADIUS = 2;

    private static final int BOMB_DAMAGE = 40;

    public String apply(Actor target, Location location){
        List<Location> nearbyLocations = location.getNearbyLocations(BOMB_RADIUS);
        nearbyLocations.add(location);
        int count = 0;
        for (Location nearby : nearbyLocations){
            if(nearby.containsAnActor()){
                Actor bombTarget = nearby.getActor();
                bombTarget.hurt(BOMB_DAMAGE);
                count++;
            }
        }
        return target + " successfully triggered the bomb trap. " + count + " actor is also affected";
    }
}
