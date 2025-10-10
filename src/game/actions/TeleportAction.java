/**
 * A package that stores all actions
 */
package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleportable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A class representing an actor teleporting
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class TeleportAction extends Action {

    /**
     * Random number generator
     */
    private final static Random random = new Random();

    /**
     * The radius of the surrounding location search
     */
    private final static int AREA_OF_EFFECT = 10;

    /**
     * The teleportable used to teleport
     */
    private Teleportable teleportable;

    /**
     * The destination of the teleportation
     */
    private Location destination;

    /**
     * The direction of the teleportation
     */
    private String direction;

    /**
     * Constructor for the TeleportAction class
     * @param destination the destination of the teleportation
     * @param direction the direction of the teleportation
     * @param teleportable the teleportable used to teleport
     */
    public TeleportAction(Location destination , String direction, Teleportable teleportable) {
        this.setDestination(destination);
        this.setDirection(direction);
        this.setTeleportable(teleportable);
    }

    /**
     * A getter for the random number generator
     * @return the random number generator
     */
    private Random getRandom() {
        return random;
    }

    /**
     * A getter for the AREA_OF_EFFECT
     * @return the radius of the surrounding location search
     */
    private int getAreaOfEffect() {
        return AREA_OF_EFFECT;
    }

    /**
     * A getter for the teleportable
     * @return the teleportable used to teleport
     */
    private Teleportable getTeleportable() {
        return this.teleportable;
    }

    /**
     * A setter for the teleportable
     * @param teleportable the teleportable used to teleport
     */
    private void setTeleportable(Teleportable teleportable) {
        this.teleportable = teleportable;
    }

    /**
     * A getter for the destination
     * @return the destination of the teleportation
     */
    private Location getDestination() {
        return this.destination;
    }

    /**
     * A setter for the destination
     * @param destination the destination of the teleportation
     */
    private void setDestination(Location destination) {
        this.destination = destination;
    }

    /**
     * A getter for the direction
     * @return the direction of the teleportation
     */
    private String getDirection() {
        return this.direction;
    }

    /**
     * A setter for the direction
     * @param direction the direction of the teleportation
     */
    private void setDirection(String direction) {
        this.direction = direction;
    }

    /**
     * A method to represent the actor teleporting
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of what happened (the result of the actor attempting to teleport) that can be displayed to the user.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location destination = this.getDestination();
        String direction = this.getDirection();
        Teleportable teleportable = this.getTeleportable();
        String returnString = teleportable.teleportedBy(actor, map, destination);
        boolean result = teleportable.generateTeleportOutcome();

        // Teleport to designated location if success
        if (result) {
            Action moveAction = new MoveActorAction(destination, "to " + direction);
            returnString += "\nSuccess! \n"+ moveAction.execute(actor, map);
        } else {
            // Teleport to random location in the map if fail
            Location randomLocation = getRandomDestination(actor,map);
            if (randomLocation != null) {
                Action action = new MoveActorAction(randomLocation, "to " + randomLocation);
                returnString += "\nFailed! " + actor +" now teleports to a random location! \n"+ action.execute(actor, map);
            } else {
                // Do nothing if current map has no available locations
                returnString += "\nFailed! " + actor + " remains in the current position! \n";
            }
        }
        return returnString;

    }

    /**
     * A method to get a random destination within the surrounding location of an actor
     * @param actor the actor that is being teleported
     * @param map the map that the actor is in
     * @return a destination that the actor would be teleported to, null if no available locations are found
     */
    public Location getRandomDestination(Actor actor, GameMap map) {
        List<Location> surroundingLocations = new ArrayList<>(map.locationOf(actor).getNearbyLocations(this.getAreaOfEffect()));
        Location finalLocation = null;
        while (!surroundingLocations.isEmpty()) {
            Location location = surroundingLocations.remove(this.getRandom().nextInt(surroundingLocations.size()));
            if (location.canActorEnter(actor)){
                finalLocation = location;
                break;
            }
        }
        return finalLocation;
    }

    /**
     * Describe what the actor will do if this Action is chosen in the menu.
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports " + this.getDirection() + " with " + this.getTeleportable();
    }
}
