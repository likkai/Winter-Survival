package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;

import java.util.ArrayList;
import java.util.Random;

/**
 * <h1>WindStateBehaviour</h1>
 * WindState Behaviour class to represent a behaviour to allow actor to fly to another place with the power of wind
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class WindStateBehaviour implements Behaviour {

    /**
     * Return move actor action which allows actor to move to a random location in the map with the power of wind
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return move actor action
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Random rand = new Random();
        NumberRange XRange = map.getXRange();
        NumberRange YRange = map.getYRange();
        ArrayList<Location> randomLocations =  new ArrayList<>();
        for (int x:XRange){
            for (int y:YRange){
                Location randomLocation = map.at(x, y);
                if (!map.isAnActorAt(randomLocation)){
                    randomLocations.add(randomLocation);
                }
            }
        }
        Location newLocation = randomLocations.get(rand.nextInt(randomLocations.size()));
        return new MoveActorAction(newLocation,"to " + newLocation);

    }
}
