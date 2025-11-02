package game.effects;

import edu.monash.fit2099.engine.positions.Location;
import game.grounds.ForceField;

/**
 * <h1>BeaconBlockEffect</h1>
 * BeaconBlockEffect class to represent a Beacon with blocking effect
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class BeaconBlockEffect extends BeaconEffect {

    /**
     * Constant to represent the radius of this effect
     */
    private static final int RADIUS = 3;

    /**
     * Constructor for this class
     */
    public BeaconBlockEffect() {
        super(RADIUS);
    }

    /**
     * Method to apply the block effect
     * This will set the outermost radius to become ForceField, which prevents
     * Non player from entering
     * @param location The location of the beacon
     * @return A String showing that the effect has been applied
     */
    @Override
    public String apply(Location location) {

        //Referenced from getNearbyLocation method in Location class
        int currentX = location.x();
        int currentY = location.y();

        int minX = Math.max(location.map().getXRange().min(), currentX - getRadius());
        int maxX = Math.min(location.map().getXRange().max(), currentX + getRadius());
        int minY = Math.max(location.map().getYRange().min(), currentY - getRadius());
        int maxY = Math.min(location.map().getYRange().max(), currentY + getRadius());
        //Find the outermost radius' locations to set it into forcefield
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                if (x == minX || y == minY || y == maxY || x == maxX) {
                    Location loc = location.map().at(x, y);
                    if (loc != null) {
                        //isLeftTop is to fix the tick method bug in engine code
                        boolean isLeftTop;
                        isLeftTop = (y <= currentY && !(y == currentY && x == maxX));
                        loc.setGround(new ForceField(isLeftTop));
                    }
                }
            }
        }


        return "Force field has been created";
    }

    /**
     * Method to describe the beacon block effect
     * @return the description of the effect
     */
    @Override
    public String toString() {
        return "BeaconBlockEffect";
    }
}
