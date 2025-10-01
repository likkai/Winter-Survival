/**
 * A package that stores all items
 */
package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleportable;
import game.positions.Fire;

import java.util.List;

/**
 * A class that represents a Tele-Door
 */
public class TeleDoor extends Item implements Teleportable {

    /**
     * The list of locations to teleport to
     */
    private final List<Location> destinations;

    /**
     * The radius of the burning tiles
     */
    private final static int RADIUS = 1;

    /**
     * The number of turns that the fire lasts for
     */
    private final static int FIRE_DURATION = 3;

    /**
     * Constructor for the TeleDoor class
     * @param name the name of the Tele-Door
     * @param destinations the list of locations to teleport to
     */
    public TeleDoor(String name, List<Location> destinations) {
        super(name,'#',false);
        this.destinations = destinations;
    }

    /**
     * List of allowable actions that can be performed on the Tele-Door when it is on the ground
     *
     * @param location the location of the ground on which the Tele-Door lies
     * @return an unmodifiable list of Actions
     */
    @Override
    public ActionList allowableActions(Location location) {
        Actor actor = location.getActor();
        ActionList actionsList = new ActionList();
        for (Location destination : destinations) {
            actionsList.add(Teleportable.generateTeleportAction(destination,actor,this));
        }
        return actionsList;
    }


    /**
     * A method to show the actor teleporting using the Tele-Door
     * @param actor the actor using this Tele-Door
     * @param map the map that the actor is in
     * @param destination the destination of the teleportation
     * @return a string that shows the actor using the Tele-Door
     */
    @Override
    public String teleportedBy(Actor actor, GameMap map, Location destination) {
        setSurroundingsOnFire(destination);
        return actor + " attempts to teleport to " + destination + " using " + this;

    }

    /**
     * A method to burn all surrounding locations
     * @param destination the location that will have all of their surrounding locations burnt
     */
    private void setSurroundingsOnFire(Location destination) {
        for (Location location: destination.getNearbyLocations(RADIUS)){
            location.setGround(new Fire(FIRE_DURATION));
        }
    }
}
