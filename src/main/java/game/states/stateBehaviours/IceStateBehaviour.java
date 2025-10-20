package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BlizzardAction;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>IceStateBehaviour</h1>
 * IceState Behaviour class to represent a behaviour to attack surrounding actors with blizzard attack
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class IceStateBehaviour implements Behaviour {
    /**
     * The radius from the actor where the actor can use blizzard attack to
     */
    public static final int RADIUS = 3;

    /**
     * Returns a BlizzardAction which attacks the surrounding actor
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return BlizzardAction
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        List<Location> nearbyLocations = here.getNearbyLocations(RADIUS);
        List<Actor> otherActors = new ArrayList<>();
        for (Location location : nearbyLocations) {
            if (location.containsAnActor()){
                Actor otherActor = location.getActor();
                otherActors.add(otherActor);
            }
        }
        return new BlizzardAction(otherActors);
    }
}
