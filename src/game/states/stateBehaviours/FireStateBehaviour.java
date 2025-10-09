package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.InfernoAction;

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

    @Override
    public Action generateAction(Actor actor, GameMap gameMap) {
        Location here = gameMap.locationOf(actor);
        List<Actor> targetLocation = new ArrayList<>();
        for (Exit exit : here.getExits()) {
            Location adjacent = exit.getDestination();
            if (!adjacent.containsAnActor()) {
                continue;
            }
            Actor target = adjacent.getActor();
            if (target == actor) {
                continue;
            }

            targetLocation.add(target);
        }
        if (!targetLocation.isEmpty()) {
            return new InfernoAction(targetLocation);
        }
        return new DoNothingAction();
    }

}
