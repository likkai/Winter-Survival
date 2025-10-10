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
 * <h1>FireStateBehaviour</h1>
 * Fire Behaviour class to represent a behaviour where dragon has Area of Effect attack, attacking all around it
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class FireStateBehaviour implements Behaviour {

    /**
     * Return move actor action which allows actor to move to a random location in the map with the power of wind
     * @param actor the Actor acting
     * @param gameMap the GameMap containing the Actor
     * @return move actor action
     */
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
