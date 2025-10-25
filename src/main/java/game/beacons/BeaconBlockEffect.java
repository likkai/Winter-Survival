package game.beacons;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.effects.CoatingEffect;

import java.util.ArrayList;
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
        //Get the outermost radius' locations to become a force field ground
        List<Location> outermostRadius = new ArrayList<>();
        outermostRadius.add(location);
        for (int i = 0; i <= RADIUS; i++) {
            List<Location> newRadiusLocations = new ArrayList<>();
            for (Location loc : outermostRadius) {
                List<Exit> exits = loc.getExits();
                for (Exit exit : exits) {
                    newRadiusLocations.add(exit.getDestination());
                }
            }
            outermostRadius = newRadiusLocations;
        }

        for (Location outermostLocation : outermostRadius) {
            outermostLocation.setGround(new ForceField());
        }

        return "Force field has been created";
    }
}
