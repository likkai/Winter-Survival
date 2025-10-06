package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;

public class SteelStateBehaviour implements Behaviour {

    public Action generateAction (Actor actor, GameMap gameMap) {
        Location here = gameMap.locationOf(actor);
        List<Location> adjacentLocation = here.getNearbyLocations(2);


        return new DoNothingAction();
    }
}
