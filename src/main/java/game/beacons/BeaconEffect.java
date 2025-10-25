package game.beacons;

import edu.monash.fit2099.engine.positions.Location;

public abstract class BeaconEffect {

    private int radius;
    public BeaconEffect(int radius) {
        setRadius(radius);
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    abstract String apply(Location location);
}
