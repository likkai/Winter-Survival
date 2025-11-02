package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.statuses.DamageBuffStatus;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>BeaconDamageBuffEffect</h1>
 * BeaconDamageBuffEffect class to represent a Beacon with damage buff effect
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class BeaconDamageBuffEffect extends BeaconEffect {

    /**
     * Constant to represent the radius of this effect
     */
    private static final int RADIUS = 3;

    /**
     * Constructor for this class
     */
    public BeaconDamageBuffEffect() {
        super(RADIUS);
    }
    /**
     * Method to apply the damage buff effect
     * This will make player that is in the radius to have damage buff status
     * which increase player's damage
     * @param location The location of the beacon
     * @return A String showing that the effect has been applied
     */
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

    /**
     * Method to describe the beacon damage buff effect
     * @return the description of the effect
     */
    @Override
    public String toString() {
        return "BeaconDamageBuffEffect";
    }
}
