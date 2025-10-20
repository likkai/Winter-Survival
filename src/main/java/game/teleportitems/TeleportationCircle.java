/**
 * A package that stores all teleport items
 */
package game.teleportitems;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleportable;
import game.grounds.Fire;

import java.util.List;

/**
 * A class that represents a teleportation circle
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class TeleportationCircle extends TeleportItem {

    /**
     * The radius of the burning tiles
     */
    private final static int RADIUS = 1;

    /**
     * The number of turns that the fire lasts for
     */
    private final static int FIRE_DURATION = 3;

    /**
     * Constructor for the TeleportationCircle class
     * @param name the name of the teleportation circle
     * @param destinations the list of locations to teleport to
     */
    public TeleportationCircle(String name, List<Location> destinations) {
        super(name,destinations,'O',false);
    }

    /**
     * A getter method for the RADIUS
     * @return the radius of the burning tiles
     */
    private int getRadius(){
        return RADIUS;
    }

    /**
     * A getter method for the FIRE_DURATION
     * @return the number of turns that the fire lasts for
     */
    private int getFireDuration(){
        return FIRE_DURATION;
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

        for (Location destination : this.getDestinations()) {
            actionsList.add(Teleportable.generateTeleportAction(destination,actor,this));
        }
        return actionsList;
    }

    /**
     * A method to show the actor teleporting using the teleportation circle
     * Additionally activates all effects that trigger upon the use of the teleportation circle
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
        List<Location> locations = origin.getNearbyLocations(this.getRadius());
        Location location = locations.get(this.getRandom().nextInt(locations.size()));
        location.setGround(new Fire(this.getFireDuration()));
    }
}

