package game.beacons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;

import java.util.ArrayList;
import java.util.List;

public class BeaconHealEffect extends BeaconEffect {

    private static final int RADIUS = 5;
    private static final int HEAL = 5;
    public BeaconHealEffect() {
        super(RADIUS);
    }

    public static int getHEAL() {
        return HEAL;
    }

    //In a radius of 5 from location (which is the beacon), if got player, heal them for +5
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
                    actor.heal(getHEAL());
                    return "Player is healed by the beacon";
                }
            }
        }
        return "No player in the beacon's radius to be healed";
    }

    @Override
    public String toString() {
        return "BeaconHealEffect";
    }
}
