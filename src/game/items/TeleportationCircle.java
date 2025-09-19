/**
 * A package that stores all items
 */
package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actionables.Teleportable;
import game.actions.TeleportAction;
import game.positions.Fire;

import java.util.List;
import java.util.Random;

/**
 * A class that represents a teleportation circle
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class TeleportationCircle extends Item implements Teleportable {

    /**
     * The list of locations to teleport to
     */
    private final List<Location> destinations;

    /**
     * Random number generator
     */
    private static final Random random = new Random();

    /**
     * Constructor for the TeleportationCircle class
     * @param name the name of the teleportation circle
     * @param destinations the list of locations to teleport to
     */
    public TeleportationCircle(String name, List<Location> destinations) {
        super(name,'O',false);
        this.destinations = destinations;
    }

    /**
     * List of allowable actions that can be performed on the teleportation circle when it is on the ground
     *
     * @param location the location of the ground on which the teleportation circle lies
     * @return an unmodifiable list of Actions
     */
    @Override
    public ActionList allowableActions(Location location) {
        Actor actor = location.getActor();
        ActionList actionsList = new ActionList();

        for (Location destination : destinations) {
            if (destination.canActorEnter(actor)) {
                actionsList.add(new TeleportAction(destination, destination.toString(), this));
            }
        }
        return actionsList;
    }

    /**
     * A method to show the actor teleporting using the teleportation circle
     * @param actor the actor using this teleportation circle
     * @param map the map that the actor is in
     * @param destination the destination of the teleportation
     * @return a string that shows the actor using the teleportation circle
     */
    @Override
    public String teleportedBy(Actor actor, GameMap map, Location destination) {
        setRandomSurroundingOnFire(map.locationOf(actor));
        return actor + " attempts to teleport to " + destination + " using " + this;
    }

    /**
     * A method to burn a random surrounding location
     * @param origin the location that will have one of their random surrounding location burnt
     */
    private void setRandomSurroundingOnFire(Location origin) {
        List<Location> locations = origin.getNearbyLocations(1);
        Location location = locations.get(random.nextInt(locations.size()));
        location.setGround(new Fire());
    }
}

