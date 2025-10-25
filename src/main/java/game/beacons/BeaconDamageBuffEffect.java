package game.beacons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;

import java.util.ArrayList;
import java.util.List;

public class BeaconDamageBuffEffect extends BeaconEffect {

    private static final int RADIUS = 3;
    public BeaconDamageBuffEffect() {
        super(RADIUS);
    }

    @Override
    public String apply(Location location) {
        List<Location> locations = new ArrayList<>();
        locations.addAll(location.getNearbyLocations(getRadius()));
        locations.add(location);
        for (Location nearbyLocation : locations) {
            if (nearbyLocation.containsAnActor())
            {
                Actor actor = nearbyLocation.getActor();
                if (actor.hasAbility(Abilities.IS_PLAYER))
                {
                    actor.addStatus(new DamageBuffStatus());
                    return "Player has been given damage buff from beacon";
                }
            }
        }
        return "No player in the beacon's radius to apply damage buff";
    }

    @Override
    public String toString() {
        return "BeaconDamageBuffEffect";
    }
}
