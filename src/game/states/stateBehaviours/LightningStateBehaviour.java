package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ThunderAction;

import java.util.ArrayList;
import java.util.List;

public class LightningStateBehaviour implements Behaviour {

    @Override
    public Action generateAction (Actor actor, GameMap gameMap) {
        Location here = gameMap.locationOf(actor);
        List<Location> adjacentLocation = new ArrayList<>();
        for (Exit exit : here.getExits()) {
            adjacentLocation.add(exit.getDestination());
        }
        return new ThunderAction();
    }

}
