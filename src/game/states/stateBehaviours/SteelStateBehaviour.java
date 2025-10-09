package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import edu.monash.fit2099.engine.positions.Exit;

import java.util.ArrayList;
import java.util.List;

public class SteelStateBehaviour implements Behaviour {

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
