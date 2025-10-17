package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.CollectFruitAction;
import game.fruits.Fruit;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>CollectFruitBehaviour</h1>
 * CollectFruitBehaviour class to represent a behaviour to collect fruit for the tamer
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class CollectFruitBehaviour implements Behaviour {

    /**
     * The radius in which the actor having the behaviour can collect fruit from
     */
    public static final int RADIUS = 3;
    /**
     * The priority of the behaviour
     */
    private static final int PRIORITY = 3;
    /**
     * The person to give the collected fruits to
     */
    private Actor tamer;

    /**
     * Constructor for the class
     * @param tamer The person to give the collected fruits to
     */
    public CollectFruitBehaviour(Actor tamer) {
        setTamer(tamer);
    }

    /**
     * Setter method for tamer attribute
     * @param tamer The person to give the collected fruits to
     */
    public void setTamer(Actor tamer) {
        this.tamer = tamer;
    }

    /**
     * Getter method for tamer attribute
     * @return The person to give the collected fruits to
     */
    public Actor getTamer() {
        return tamer;
    }


    /**
     * Method to generate collectfruit actions to give the collected fruits to the tamer
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return CollectFruit action to give the collected fruits to the tamer
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        List<Fruit> fruits = new ArrayList<>();
        Location here = map.locationOf(actor);
        List<Location> nearbyLocations = here.getNearbyLocations(RADIUS);
        for (Location location : nearbyLocations) {
            List<Fruit> fruitInLocation = location.getItemsAs(Fruit.class);
            for (Fruit fruit : fruitInLocation) {
                fruits.add(fruit);
                location.removeItem(fruit);
            }
        }
        return new CollectFruitAction(getTamer(),fruits);
    }

    /**
     * Get the priority of this behaviour.
     * @return the priority of this behaviour
     */
    public static int getPriority() {
        return PRIORITY;
    }
}
