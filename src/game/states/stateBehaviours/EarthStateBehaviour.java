package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.CreateRockAction;

import java.util.List;
import java.util.Random;

/**
 * <h1>EarthStateBehaviour</h1>
 * EarthState Behaviour class to represent a behaviour to create a Rock to try to block the player
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class EarthStateBehaviour implements Behaviour {

    private final Random random = new Random();

    public static final int RADIUS = 5;
    @Override
    public Action generateAction(Actor actor, GameMap map) {

        Location here = map.locationOf(actor);
        List<Location> nearbyLocations = here.getNearbyLocations(RADIUS);
        if (!nearbyLocations.isEmpty()){
            Location randomLocation = nearbyLocations.get(random.nextInt(nearbyLocations.size()));
            return new CreateRockAction(randomLocation);
        }

        return new DoNothingAction();
    }
}
