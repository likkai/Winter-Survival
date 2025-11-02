package game.effects;

import edu.monash.fit2099.engine.positions.Location;

/**
 * <h1>BeaconEffect</h1>
 * Abstract BeaconEffect class to represent a beacon effect
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public abstract class BeaconEffect {

    /**
     * The radius of the effect
     */
    private int radius;

    /**
     * Constructor for this class
     * @param radius the radius of the effect
     */
    public BeaconEffect(int radius) {
        setRadius(radius);
    }

    /**
     * Method to get the radius
     * @return The radius of the effect
     */
    public int getRadius() {
        return radius;
    }

    /**
     * Method to set the radius
     * @param radius The radius of the effect
     */
    public void setRadius(int radius) {
        this.radius = radius;
    }

    /**
     * Method to apply the effect
     * @param location The location of the beacon
     * @return A String showing that the effect has been applied
     */
    public abstract String apply(Location location);
}
