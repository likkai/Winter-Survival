package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.FireDAction;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>EarthStateBehaviour</h1>
 * EarthState Behaviour class to represent a behaviour to create a Rock to try to block the player
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */

public class FireStateBehaviour implements Behaviour {

    public Action generateAction(Actor actor, GameMap gameMap){
        Location here = gameMap.locationOf(actor);
        List<Location> adjacentLocation = here.getNearbyLocations(2);
        List<Actor> otherActor = new ArrayList<>();
        for (Location location : adjacentLocation) {
            if (location.containsAnActor()) {
                otherActor.add(actor);
            }
        }
        return new FireDAction(otherActor);
    }

}
