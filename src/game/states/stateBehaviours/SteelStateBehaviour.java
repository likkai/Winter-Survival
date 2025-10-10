package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>SteelStateBehaviour</h1>
 * Steel Behaviour class to represent a behaviour where dragon enters hibernation, rapidly healing each turn.
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */
public class SteelStateBehaviour implements Behaviour {

    /**
     * Return move actor action which allows actor to move to a random location in the map with the power of wind
     * @param actor the Actor acting
     * @param gameMap the GameMap containing the Actor
     * @return move actor action
     */
    @Override
    public Action generateAction (Actor actor, GameMap gameMap) {
        Location location = gameMap.locationOf(actor);
        List<Location> targetLocation = new ArrayList<>();
        for (Exit exit : location.getExits()) {
            targetLocation.add(exit.getDestination());
        }
        return null;
    }
}
