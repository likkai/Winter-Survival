package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BlizzardAction;

import java.util.ArrayList;
import java.util.List;

public class IceStateBehaviour implements Behaviour {
    public static final int RADIUS = 3;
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
