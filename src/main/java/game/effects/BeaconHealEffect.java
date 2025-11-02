package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>BeaconHealEffect</h1>
 * BeaconHealEffect class to represent a Beacon with healing effect
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class BeaconHealEffect extends BeaconEffect {

    /**
     * Constant to represent the radius of the effect
     */
    private static final int RADIUS = 5;
    /**
     * Constant to represent the amount of healing done per tick of effect
     */
    private static final int HEAL = 5;

    /**
     * Constructor for this class
     */
    public BeaconHealEffect() {
        super(RADIUS);
    }

    /**
     * Method to get the amount of healing done per tick of effect
     * @return the amount of healing done per tick of effect
     */
    public static int getHEAL() {
        return HEAL;
    }

    /**
     * Method to apply the heal effect
     * Player in the radius will be healed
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
                    actor.heal(getHEAL());
                    return "Player is healed by the beacon";
                }
            }
        }
        return "No player in the beacon's radius to be healed";
    }

    /**
     * Method to describe the effect
     * @return The description of the effect
     */
    @Override
    public String toString() {
        return "BeaconHealEffect";
    }
}
