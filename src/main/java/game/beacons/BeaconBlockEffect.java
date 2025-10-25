package game.beacons;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.effects.CoatingEffect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BeaconBlockEffect extends BeaconEffect {

    private static final int RADIUS = 3;
    public BeaconBlockEffect() {
        super(RADIUS);
    }
    //For radius of 4 in this location(which is the beacon), if non player, then block
    //Done by setting the outermost radius to become all force field ground
    @Override
    public String apply(Location location) {

        //Referenced from getNearbyLocation method in Location class
        List<Location> outermostRadius = new ArrayList<>();
        int currentX = location.x();
        int currentY = location.y();

        int minX = Math.max(location.map().getXRange().min(), currentX - getRadius());
        int maxX = Math.min(location.map().getXRange().max(), currentX + getRadius());
        int minY = Math.max(location.map().getYRange().min(), currentY - getRadius());
        int maxY = Math.min(location.map().getYRange().max(), currentY + getRadius());

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                if (x == minX || x == maxX || y == minY || y == maxY) {
                    Location loc = location.map().at(x, y);
                    if (loc != null) {
                        outermostRadius.add(loc);
                    }
                }
            }
        }
        for (Location outermostLocation : outermostRadius) {
            outermostLocation.setGround(new ForceField());
        }

        return "Force field has been created";
    }

    @Override
    public String toString() {
        return "BeaconBlockEffect";
    }
}
