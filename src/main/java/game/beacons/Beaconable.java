package game.beacons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Beaconable {

    String beaconBy(Actor actor, GameMap map);
}
